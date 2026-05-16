package com.translation.controller;

import com.translation.model.PromptTemplate;
import com.translation.service.PromptService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/config/prompts")
@RequiredArgsConstructor
public class PromptController {

    private final PromptService promptService;

    @GetMapping
    public ResponseEntity<PromptTemplate> getPromptTemplate() {
        log.info("GET /api/config/prompts - Retrieving prompt template");
        PromptTemplate template = promptService.getPromptTemplate();
        return ResponseEntity.ok(template);
    }

    @PostMapping
    public ResponseEntity<PromptTemplate> savePromptTemplate(@Valid @RequestBody PromptTemplate template) {
        log.info("POST /api/config/prompts - Saving prompt template");
        PromptTemplate saved = promptService.savePromptTemplate(template);
        return ResponseEntity.ok(saved);
    }
}
