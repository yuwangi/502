package com.translation.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.translation.config.FileStorageConfig;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@Slf4j
@Service
@RequiredArgsConstructor
public class FileStorageService {

    private final FileStorageConfig fileStorageConfig;
    private final ObjectMapper objectMapper;

    public <T> T readFromFile(Path filePath, Class<T> clazz) throws IOException {
        if (!Files.exists(filePath)) {
            log.warn("File does not exist: {}", filePath);
            return null;
        }
        
        String content = Files.readString(filePath);
        return objectMapper.readValue(content, clazz);
    }

    public <T> void writeToFile(Path filePath, T data) throws IOException {
        String content = objectMapper.writerWithDefaultPrettyPrinter()
                .writeValueAsString(data);
        Files.writeString(filePath, content);
        log.info("Data written to file: {}", filePath);
    }

    public boolean fileExists(Path filePath) {
        return Files.exists(filePath);
    }

    public void deleteFile(Path filePath) throws IOException {
        if (Files.exists(filePath)) {
            Files.delete(filePath);
            log.info("File deleted: {}", filePath);
        }
    }
}
