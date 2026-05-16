package com.translation.service;

import com.translation.config.FileStorageConfig;
import com.translation.model.PromptTemplate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Path;

@Slf4j
@Service
@RequiredArgsConstructor
public class PromptService {

    private static final String PROMPT_FILE = "prompts.json";
    
    private final FileStorageService fileStorageService;
    private final FileStorageConfig fileStorageConfig;

    public PromptTemplate getPromptTemplate() {
        try {
            Path promptPath = fileStorageConfig.getConfigFilePath(PROMPT_FILE);
            PromptTemplate template = fileStorageService.readFromFile(promptPath, PromptTemplate.class);
            
            if (template == null) {
                log.info("No prompt template found, returning default");
                return PromptTemplate.getDefault();
            }
            
            return template;
        } catch (IOException e) {
            log.error("Error reading prompt template", e);
            throw new RuntimeException("Failed to read prompt template", e);
        }
    }

    public PromptTemplate savePromptTemplate(PromptTemplate template) {
        try {
            Path promptPath = fileStorageConfig.getConfigFilePath(PROMPT_FILE);
            fileStorageService.writeToFile(promptPath, template);
            log.info("Prompt template saved successfully");
            return template;
        } catch (IOException e) {
            log.error("Error saving prompt template", e);
            throw new RuntimeException("Failed to save prompt template", e);
        }
    }
}
