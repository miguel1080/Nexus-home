package br.com.gestcondominio.storage.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Service
public class FileSystemStorageService implements StorageService {

    private static final Logger log = LoggerFactory.getLogger(FileSystemStorageService.class);
    private final Path basePath;

    public FileSystemStorageService(@Value("${app.storage.base-path:logs/documents}") String basePath) {
        this.basePath = Paths.get(basePath).toAbsolutePath().normalize();
    }

    @Override
    public String storeFile(byte[] content, String unitCode, String documentType) {
        LocalDate now = LocalDate.now();
        String year = String.valueOf(now.getYear());
        String month = String.format("%02d", now.getMonthValue());
        String timestamp = now.format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String fileName = documentType + "_" + timestamp + ".pdf";

        Path folder = basePath.resolve(year).resolve(month).resolve(unitCode);
        Path filePath = folder.resolve(fileName);

        try {
            Files.createDirectories(folder);
            Files.write(filePath, content);
            log.info("Stored file: {}", filePath);
            return filePath.toString();
        } catch (IOException e) {
            throw new RuntimeException("Failed to store file: " + filePath, e);
        }
    }

    public byte[] loadFile(String filePath) {
        try {
            return Files.readAllBytes(Paths.get(filePath));
        } catch (IOException e) {
            throw new RuntimeException("Failed to read file: " + filePath, e);
        }
    }
}