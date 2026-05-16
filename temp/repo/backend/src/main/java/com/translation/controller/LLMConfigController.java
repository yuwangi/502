package com.translation.controller;

import com.translation.model.LLMConfig;
import com.translation.service.LLMConfigService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/config/llm")
@RequiredArgsConstructor
public class LLMConfigController {

    private final LLMConfigService llmConfigService;

    @GetMapping
    public ResponseEntity<LLMConfig> getConfig() {
        log.info("GET /api/config/llm - Retrieving LLM configuration");
        LLMConfig config = llmConfigService.getConfig();
        return ResponseEntity.ok(config);
    }

    @PostMapping
    public ResponseEntity<LLMConfig> saveConfig(@Valid @RequestBody LLMConfig config) {
        log.info("POST /api/config/llm - Saving LLM configuration");
        LLMConfig saved = llmConfigService.saveConfig(config);
        return ResponseEntity.ok(saved);
    }
}
