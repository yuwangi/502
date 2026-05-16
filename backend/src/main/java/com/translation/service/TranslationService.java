package com.translation.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.translation.model.LLMConfig;
import com.translation.model.PromptTemplate;
import com.translation.model.TranslationRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import okhttp3.*;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

@Slf4j
@Service
@RequiredArgsConstructor
public class TranslationService {

    private final LLMConfigService llmConfigService;
    private final PromptService promptService;
    private final ObjectMapper objectMapper;
    
    private final OkHttpClient httpClient = new OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(60, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build();

    public String translate(TranslationRequest request) throws IOException {
        LLMConfig config = llmConfigService.getConfig();
        PromptTemplate promptTemplate = promptService.getPromptTemplate();
        
        // Validate configuration
        if ("your-api-key-here".equals(config.getApiKey())) {
            throw new IllegalStateException("Please configure your LLM API key first");
        }
        
        // Build prompt
        String userPrompt = buildUserPrompt(promptTemplate, request);
        
        // Build request body for OpenAI-compatible API
        String requestBody = buildRequestBody(config, promptTemplate.getSystemPrompt(), userPrompt);
        
        log.info("Sending translation request to LLM API");
        log.debug("Request body: {}", requestBody);
        
        // Make API call
        Request httpRequest = new Request.Builder()
                .url(config.getApiEndpoint())
                .addHeader("Authorization", "Bearer " + config.getApiKey())
                .addHeader("Content-Type", "application/json")
                .post(RequestBody.create(requestBody, MediaType.get("application/json")))
                .build();
        
        try (Response response = httpClient.newCall(httpRequest).execute()) {
            if (!response.isSuccessful()) {
                String errorBody = response.body() != null ? response.body().string() : "No error body";
                log.error("LLM API request failed: {} - {}", response.code(), errorBody);
                throw new IOException("LLM API request failed: " + response.code() + " - " + errorBody);
            }
            
            String responseBody = response.body().string();
            log.debug("Response body: {}", responseBody);
            
            return extractTranslation(responseBody);
        }
    }

    private String buildUserPrompt(PromptTemplate template, TranslationRequest request) {
        return template.getUserPromptTemplate()
                .replace("{sourceLanguage}", request.getSourceLanguage())
                .replace("{targetLanguage}", request.getTargetLanguage())
                .replace("{text}", request.getText());
    }

    private String buildRequestBody(LLMConfig config, String systemPrompt, String userPrompt) throws IOException {
        // Build OpenAI-compatible request
        var messages = objectMapper.createArrayNode();
        
        var systemMessage = objectMapper.createObjectNode();
        systemMessage.put("role", "system");
        systemMessage.put("content", systemPrompt);
        messages.add(systemMessage);
        
        var userMessage = objectMapper.createObjectNode();
        userMessage.put("role", "user");
        userMessage.put("content", userPrompt);
        messages.add(userMessage);
        
        var requestBody = objectMapper.createObjectNode();
        requestBody.put("model", config.getModelName());
        requestBody.set("messages", messages);
        requestBody.put("temperature", config.getTemperature());
        requestBody.put("max_tokens", config.getMaxTokens());
        requestBody.put("top_p", config.getTopP());
        requestBody.put("frequency_penalty", config.getFrequencyPenalty());
        requestBody.put("presence_penalty", config.getPresencePenalty());
        
        return objectMapper.writeValueAsString(requestBody);
    }

    private String extractTranslation(String responseBody) throws IOException {
        JsonNode root = objectMapper.readTree(responseBody);
        
        // Extract from OpenAI-compatible response format
        JsonNode choices = root.get("choices");
        if (choices != null && choices.isArray() && choices.size() > 0) {
            JsonNode message = choices.get(0).get("message");
            if (message != null) {
                JsonNode content = message.get("content");
                if (content != null) {
                    return content.asText().trim();
                }
            }
        }
        
        throw new IOException("Failed to extract translation from LLM response");
    }
}
