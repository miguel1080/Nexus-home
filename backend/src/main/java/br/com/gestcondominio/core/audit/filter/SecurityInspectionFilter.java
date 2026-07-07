package br.com.gestcondominio.core.audit.filter;

import br.com.gestcondominio.core.audit.inspector.PayloadInspector;
import br.com.gestcondominio.core.audit.service.AuditService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class SecurityInspectionFilter extends OncePerRequestFilter {

    private final PayloadInspector payloadInspector;
    private final AuditService auditService;

    public SecurityInspectionFilter(PayloadInspector payloadInspector, AuditService auditService) {
        this.payloadInspector = payloadInspector;
        this.auditService = auditService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        CachedBodyHttpServletRequest wrappedRequest = new CachedBodyHttpServletRequest(request);

        byte[] body = wrappedRequest.getInputStream().readAllBytes();
        if (body.length > 0) {
            String payload = new String(body, StandardCharsets.UTF_8);
            PayloadInspector.InspectionResult result = payloadInspector.inspect(payload);
            if (result.isThreatDetected()) {
                auditService.logSecurity(
                        request.getRemoteAddr(),
                        request.getRequestURI(),
                        request.getMethod(),
                        payload,
                        result.getThreatType()
                );

                response.setStatus(HttpStatus.FORBIDDEN.value());
                response.setContentType(MediaType.APPLICATION_JSON_VALUE);
                response.getWriter().write("{\"error\":\"Malicious payload detected: " + result.getThreatType() + "\"}");
                return;
            }
        }
        filterChain.doFilter(wrappedRequest, response);
    }
}
