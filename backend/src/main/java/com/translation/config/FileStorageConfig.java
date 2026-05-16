package com.translation.config;

import jakarta.annotation.PostConstruct;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Slf4j
@Getter
@Configuration
public class FileStorageConfig {

    @Value("${storage.data-dir}")
    private String dataDir;

    @Value("${storage.config-dir}")
    private String configDir;

    @Value("${storage.translations-dir}")
    private String translationsDir;

    @PostConstruct
    public void init() {
        try {
            // Create directories if they don't exist
            createDirectoryIfNotExists(dataDir);
            createDirectoryIfNotExists(configDir);
            createDirectoryIfNotExists(translationsDir);
            
            log.info("File storage initialized successfully");
            log.info("Data directory: {}", dataDir);
            log.info("Config directory: {}", configDir);
            log.info("Translations directory: {}", translationsDir);
        } catch (IOException e) {
            log.error("Failed to initialize file storage directories", e);
            throw new RuntimeException("Failed to initialize file storage", e);
        }
    }

    private void createDirectoryIfNotExists(String dir) throws IOException {
        Path path = Paths.get(dir);
        if (!Files.exists(path)) {
            Files.createDirectories(path);
            log.info("Created directory: {}", dir);
        }
    }

    public Path getConfigFilePath(String filename) {
        return Paths.get(configDir, filename);
    }

    public Path getTranslationsFilePath(String filename) {
        return Paths.get(translationsDir, filename);
    }
}
