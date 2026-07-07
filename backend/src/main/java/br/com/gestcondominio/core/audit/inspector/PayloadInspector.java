package br.com.gestcondominio.core.audit.inspector;

import org.springframework.stereotype.Component;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Pattern;

@Component
public class PayloadInspector {

    private static final Map<Pattern, String> PATTERNS = new LinkedHashMap<>();

    static {
        PATTERNS.put(Pattern.compile("(union\\s+all\\s+select|union\\s+select)", Pattern.CASE_INSENSITIVE), "SQL_INJECTION");
        PATTERNS.put(Pattern.compile("['\"]\\s*or\\s*['\"]\\s*['\"]\\s*=", Pattern.CASE_INSENSITIVE), "SQL_INJECTION");
        PATTERNS.put(Pattern.compile("(['\"])\\s*or\\s*\\1\\s*=\\s*\\1", Pattern.CASE_INSENSITIVE), "SQL_INJECTION");
        PATTERNS.put(Pattern.compile("--[\\s]|;\\s*drop\\s+", Pattern.CASE_INSENSITIVE), "SQL_INJECTION");
        PATTERNS.put(Pattern.compile("exec\\s*\\(|execute\\s*\\(|xp_cmdshell", Pattern.CASE_INSENSITIVE), "SQL_INJECTION");
        PATTERNS.put(Pattern.compile("<script[^>]*>", Pattern.CASE_INSENSITIVE), "XSS");
        PATTERNS.put(Pattern.compile("on\\w+\\s*=\\s*['\"]?[^'\"\\s>]+", Pattern.CASE_INSENSITIVE), "XSS");
        PATTERNS.put(Pattern.compile("javascript\\s*:", Pattern.CASE_INSENSITIVE), "XSS");
        PATTERNS.put(Pattern.compile("alert\\s*\\(['\"]", Pattern.CASE_INSENSITIVE), "XSS");
        PATTERNS.put(Pattern.compile("document\\.cookie", Pattern.CASE_INSENSITIVE), "XSS");
    }

    public InspectionResult inspect(String payload) {
        if (payload == null || payload.isEmpty()) {
            return new InspectionResult(false, null);
        }
        for (Map.Entry<Pattern, String> entry : PATTERNS.entrySet()) {
            if (entry.getKey().matcher(payload).find()) {
                return new InspectionResult(true, entry.getValue());
            }
        }
        return new InspectionResult(false, null);
    }

    public static class InspectionResult {
        private final boolean threatDetected;
        private final String threatType;

        public InspectionResult(boolean threatDetected, String threatType) {
            this.threatDetected = threatDetected;
            this.threatType = threatType;
        }

        public boolean isThreatDetected() { return threatDetected; }
        public String getThreatType() { return threatType; }
    }
}
