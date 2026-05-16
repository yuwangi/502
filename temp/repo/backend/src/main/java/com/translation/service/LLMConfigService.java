package com.translation.service;

import com.translation.config.FileStorageConfig;
import com.translation.model.LLMConfig;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Path;

@Slf4j
@Service
@RequiredArgsConstructor
public class LLMConfigService {

    private static final String CONFIG_FILE = "llm-config.json";
    
    private final FileStorageService fileStorageService;
    private final FileStorageConfig fileStorageConfig;

    public LLMConfig getConfig() {
        try {
            Path configPath = fileStorageConfig.getConfigFilePath(CONFIG_FILE);
            LLMConfig config = fileStorageService.readFromFile(configPath, LLMConfig.class);
            
            if (config == null) {
                log.info("No LLM config found, returning default");
                return getDefaultConfig();
            }
            
            return config;
        } catch (IOException e) {
            log.error("Error reading LLM config", e);
            throw new RuntimeException("Failed to read LLM configuration", e);
        }
    }

    public LLMConfig saveConfig(LLMConfig config) {
        try {
            Path configPath = fileStorageConfig.getConfigFilePath(CONFIG_FILE);
            fileStorageService.writeToFile(configPath, config);
            log.info("LLM config saved successfully");
            return config;
        } catch (IOException e) {
            log.error("Error saving LLM config", e);
            throw new RuntimeException("Failed to save LLM configuration", e);
        }
    }

    private LLMConfig getDefaultConfig() {
        LLMConfig config = new LLMConfig();
        config.setApiEndpoint("https://api.openai.com/v1/chat/completions");
        config.setApiKey("your-api-key-here");
        config.setModelName("gpt-3.5-turbo");
        config.setTemperature(0.3);
        config.setMaxTokens(2000);
        config.setTopP(1.0);
        config.setFrequencyPenalty(0.0);
        config.setPresencePenalty(0.0);
        return config;
    }
}
