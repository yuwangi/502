package com.translation.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TranslationResponse {
    
    private String translatedText;
    private String sourceLanguage;
    private String targetLanguage;
    private String originalText;
    private Long timestamp;
    
    public static TranslationResponse from(TranslationRequest request, String translatedText) {
        return new TranslationResponse(
            translatedText,
            request.getSourceLanguage(),
            request.getTargetLanguage(),
            request.getText(),
            System.currentTimeMillis()
        );
    }
}
