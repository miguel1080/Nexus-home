package br.com.gestcondominio.core.audit.listener;

import br.com.gestcondominio.core.audit.event.AuditLogEvent;
import br.com.gestcondominio.core.audit.service.AuditService;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PostPersist;
import jakarta.persistence.PreRemove;
import jakarta.persistence.PreUpdate;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

@Component
public class AuditEntityListener implements ApplicationContextAware {

    private static AuditService auditService;
    private static EntityManager entityManager;
    private static ApplicationContext applicationContext;

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        AuditEntityListener.auditService = applicationContext.getBean(AuditService.class);
        AuditEntityListener.entityManager = applicationContext.getBean(EntityManager.class);
        AuditEntityListener.applicationContext = applicationContext;
    }

    @PostPersist
    public void postPersist(Object entity) {
        String entityName = entity.getClass().getSimpleName();
        Long entityId = extractId(entity);
        String json = auditService.toJson(entity);
        String username = auditService.extractUsername();
        applicationContext.publishEvent(new AuditLogEvent(entityName, entityId, "CREATE", username, null, json));
    }

    @PreUpdate
    public void preUpdate(Object entity) {
        String entityName = entity.getClass().getSimpleName();
        Long entityId = extractId(entity);
        String newData = auditService.toJson(entity);
        String oldData = findOldData(entity, entityId);
        String username = auditService.extractUsername();
        applicationContext.publishEvent(new AuditLogEvent(entityName, entityId, "UPDATE", username, oldData, newData));
    }

    @PreRemove
    public void preRemove(Object entity) {
        String entityName = entity.getClass().getSimpleName();
        Long entityId = extractId(entity);
        String json = auditService.toJson(entity);
        String username = auditService.extractUsername();
        applicationContext.publishEvent(new AuditLogEvent(entityName, entityId, "DELETE", username, json, null));
    }

    private String findOldData(Object entity, Long entityId) {
        if (entityId == null) return null;
        try {
            entityManager.detach(entity);
            Object oldState = entityManager.find(entity.getClass(), entityId);
            String oldJson = auditService.toJson(oldState);
            entityManager.merge(entity);
            return oldJson;
        } catch (Exception e) {
            return "{\"error\":\"Failed to capture old state: " + e.getMessage() + "\"}";
        }
    }

    private Long extractId(Object entity) {
        try {
            return (Long) entity.getClass().getMethod("getId").invoke(entity);
        } catch (Exception e) {
            return null;
        }
    }
}
