package com.translation.controller;

import com.translation.model.TranslationHistory;
import com.translation.service.HistoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/history")
@RequiredArgsConstructor
public class HistoryController {

    private final HistoryService historyService;

    @GetMapping
    public ResponseEntity<List<TranslationHistory>> getHistory() {
        log.info("GET /api/history - Retrieving translation history");
        List<TranslationHistory> history = historyService.getHistory();
        return ResponseEntity.ok(history);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHistoryItem(@PathVariable String id) {
        log.info("DELETE /api/history/{} - Deleting translation history item", id);
        historyService.deleteHistoryItem(id);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping
    public ResponseEntity<Void> clearHistory() {
        log.info("DELETE /api/history - Clearing all translation history");
        historyService.clearHistory();
        return ResponseEntity.ok().build();
    }
}
