package com.translation.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.translation.config.FileStorageConfig;
import com.translation.model.TranslationHistory;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class HistoryService {

    private static final String HISTORY_FILE = "history.json";
    private static final int MAX_HISTORY_SIZE = 1000;
    
    private final FileStorageService fileStorageService;
    private final FileStorageConfig fileStorageConfig;
    private final ObjectMapper objectMapper;

    public List<TranslationHistory> getHistory() {
        try {
            Path historyPath = fileStorageConfig.getTranslationsFilePath(HISTORY_FILE);
            
            if (!fileStorageService.fileExists(historyPath)) {
                return new ArrayList<>();
            }
            
            String content = java.nio.file.Files.readString(historyPath);
            List<TranslationHistory> history = objectMapper.readValue(
                content, 
                new TypeReference<List<TranslationHistory>>() {}
            );
            
            // Return in reverse chronological order
            Collections.reverse(history);
            return history;
        } catch (IOException e) {
            log.error("Error reading translation history", e);
            return new ArrayList<>();
        }
    }

    public TranslationHistory addToHistory(TranslationHistory item) {
        try {
            List<TranslationHistory> history = getHistory();
            
            // Reverse back to chronological order for appending
            Collections.reverse(history);
            
            history.add(item);
            
            // Keep only the most recent items
            if (history.size() > MAX_HISTORY_SIZE) {
                history = history.subList(history.size() - MAX_HISTORY_SIZE, history.size());
            }
            
            Path historyPath = fileStorageConfig.getTranslationsFilePath(HISTORY_FILE);
            fileStorageService.writeToFile(historyPath, history);
            
            log.info("Added item to translation history: {}", item.getId());
            return item;
        } catch (IOException e) {
            log.error("Error adding to translation history", e);
            throw new RuntimeException("Failed to save translation history", e);
        }
    }

    public void deleteHistoryItem(String id) {
        try {
            List<TranslationHistory> history = getHistory();
            
            List<TranslationHistory> updated = history.stream()
                    .filter(item -> !item.getId().equals(id))
                    .collect(Collectors.toList());
            
            // Reverse back to chronological order
            Collections.reverse(updated);
            
            Path historyPath = fileStorageConfig.getTranslationsFilePath(HISTORY_FILE);
            fileStorageService.writeToFile(historyPath, updated);
            
            log.info("Deleted translation history item: {}", id);
        } catch (IOException e) {
            log.error("Error deleting translation history", e);
            throw new RuntimeException("Failed to delete translation history item", e);
        }
    }

    public void clearHistory() {
        try {
            Path historyPath = fileStorageConfig.getTranslationsFilePath(HISTORY_FILE);
            fileStorageService.writeToFile(historyPath, new ArrayList<>());
            log.info("Cleared translation history");
        } catch (IOException e) {
            log.error("Error clearing translation history", e);
            throw new RuntimeException("Failed to clear translation history", e);
        }
    }
}
