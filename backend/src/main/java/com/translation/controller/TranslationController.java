package com.translation.controller;

import com.translation.model.TranslationHistory;
import com.translation.model.TranslationRequest;
import com.translation.model.TranslationResponse;
import com.translation.service.HistoryService;
import com.translation.service.TranslationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@Slf4j
@RestController
@RequestMapping("/api/translate")
@RequiredArgsConstructor
public class TranslationController {

    private final TranslationService translationService;
    private final HistoryService historyService;

    @PostMapping
    public ResponseEntity<TranslationResponse> translate(@Valid @RequestBody TranslationRequest request) {
        log.info("POST /api/translate - Translating from {} to {}", 
                request.getSourceLanguage(), request.getTargetLanguage());
        
        try {
            String translatedText = translationService.translate(request);
            TranslationResponse response = TranslationResponse.from(request, translatedText);
            
            // Save to history
            TranslationHistory historyItem = TranslationHistory.from(response);
            historyService.addToHistory(historyItem);
            
            return ResponseEntity.ok(response);
        } catch (IOException e) {
            log.error("Translation failed", e);
            return ResponseEntity.internalServerError().build();
        } catch (IllegalStateException e) {
            log.error("Configuration error", e);
            return ResponseEntity.badRequest().build();
        }
    }
}
