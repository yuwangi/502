package com.translation.model;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TranslationRequest {
    
    @NotBlank(message = "Source language is required")
    private String sourceLanguage;
    
    @NotBlank(message = "Target language is required")
    private String targetLanguage;
    
    @NotBlank(message = "Text to translate is required")
    private String text;
}
