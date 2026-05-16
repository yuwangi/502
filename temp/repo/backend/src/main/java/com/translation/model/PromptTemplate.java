package com.translation.model;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PromptTemplate {
    
    @NotBlank(message = "System prompt is required")
    private String systemPrompt;
    
    @NotBlank(message = "User prompt template is required")
    private String userPromptTemplate;
    
    // Default constructor with default prompts
    public static PromptTemplate getDefault() {
        PromptTemplate template = new PromptTemplate();
        template.setSystemPrompt(
            "You are a professional translator. Your task is to accurately translate text " +
            "from one language to another while preserving the meaning, tone, and style. " +
            "Only return the translated text without any additional explanations."
        );
        template.setUserPromptTemplate(
            "Translate the following text from {sourceLanguage} to {targetLanguage}:\n\n{text}"
        );
        return template;
    }
}
