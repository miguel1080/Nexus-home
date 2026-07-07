package br.com.gestcondominio.core.audit.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class AuditService {

    private static final Path LOG_DIR = Paths.get("logs");
    private static final Path BUSINESS_LOG = LOG_DIR.resolve("business_audit.json");
    private static final Path SECURITY_LOG = LOG_DIR.resolve("security_audit.json");

    private final ObjectMapper objectMapper;

    public AuditService(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public void logBusinessAudit(String entityName, Long entityId, String action, String username, String oldData, String newData) {
        try {
            Map<String, Object> entry = new LinkedHashMap<>();
            entry.put("timestamp", LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
            entry.put("entityName", entityName);
            entry.put("entityId", entityId);
            entry.put("action", action);
            entry.put("username", username);
            entry.put("oldData", oldData);
            entry.put("newData", newData);
            appendToFile(BUSINESS_LOG, objectMapper.writeValueAsString(entry));
        } catch (Exception e) {
            System.err.println("Failed to write business audit log: " + e.getMessage());
        }
    }

    public void logSecurity(String ipAddress, String endpoint, String httpMethod, String maliciousPayload, String threatType) {
        try {
            Map<String, Object> entry = new LinkedHashMap<>();
            entry.put("timestamp", LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
            entry.put("ipAddress", ipAddress);
            entry.put("endpoint", endpoint);
            entry.put("httpMethod", httpMethod);
            entry.put("maliciousPayload", maliciousPayload);
            entry.put("threatType", threatType);
            appendToFile(SECURITY_LOG, objectMapper.writeValueAsString(entry));
        } catch (Exception e) {
            System.err.println("Failed to write security audit log: " + e.getMessage());
        }
    }

    private void appendToFile(Path path, String line) {
        try {
            Files.createDirectories(path.getParent());
            Files.writeString(path, line + System.lineSeparator(), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.err.println("Failed to write log file " + path + ": " + e.getMessage());
        }
    }

    public String extractUsername() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getName())) {
            return auth.getName();
        }
        return "system";
    }

    public String toJson(Object entity) {
        try {
            return objectMapper.writeValueAsString(entity);
        } catch (Exception e) {
            return "{\"error\":\"Failed to serialize: " + e.getMessage() + "\"}";
        }
    }
}
