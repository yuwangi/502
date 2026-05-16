package com.translation.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TranslationHistory {
    
    private String id;
    private String sourceLanguage;
    private String targetLanguage;
    private String originalText;
    private String translatedText;
    private Long timestamp;
    
    public static TranslationHistory from(TranslationResponse response) {
        return new TranslationHistory(
            UUID.randomUUID().toString(),
            response.getSourceLanguage(),
            response.getTargetLanguage(),
            response.getOriginalText(),
            response.getTranslatedText(),
            response.getTimestamp()
        );
    }
}
