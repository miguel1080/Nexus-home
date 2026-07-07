package br.com.gestcondominio.core.audit.listener;

import br.com.gestcondominio.core.audit.event.AuditLogEvent;
import br.com.gestcondominio.core.audit.service.AuditService;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
public class AuditLogEventListener {

    private final AuditService auditService;

    public AuditLogEventListener(AuditService auditService) {
        this.auditService = auditService;
    }

    @Async
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handleAuditLogEvent(AuditLogEvent event) {
        auditService.logBusinessAudit(
                event.getEntityName(),
                event.getEntityId(),
                event.getAction(),
                event.getUsername(),
                event.getOldData(),
                event.getNewData()
        );
    }
}
