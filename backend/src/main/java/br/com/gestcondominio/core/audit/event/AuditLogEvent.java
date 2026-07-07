package br.com.gestcondominio.core.audit.event;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;

public class AuditLogEvent implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String entityName;
    private Long entityId;
    private String action;
    private String username;
    private String oldData;
    private String newData;

    public AuditLogEvent(String entityName, Long entityId, String action, String username, String oldData, String newData) {
        this.entityName = entityName;
        this.entityId = entityId;
        this.action = action;
        this.username = username;
        this.oldData = oldData;
        this.newData = newData;
    }

    public String getEntityName() { return entityName; }
    public void setEntityName(String entityName) { this.entityName = entityName; }
    public Long getEntityId() { return entityId; }
    public void setEntityId(Long entityId) { this.entityId = entityId; }
    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getOldData() { return oldData; }
    public void setOldData(String oldData) { this.oldData = oldData; }
    public String getNewData() { return newData; }
    public void setNewData(String newData) { this.newData = newData; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AuditLogEvent that = (AuditLogEvent) o;
        return Objects.equals(entityName, that.entityName)
                && Objects.equals(entityId, that.entityId)
                && Objects.equals(action, that.action)
                && Objects.equals(username, that.username)
                && Objects.equals(oldData, that.oldData)
                && Objects.equals(newData, that.newData);
    }

    @Override
    public int hashCode() {
        return Objects.hash(entityName, entityId, action, username, oldData, newData);
    }

    @Override
    public String toString() {
        return "AuditLogEvent{"
                + "entityName='" + entityName + '\''
                + ", entityId=" + entityId
                + ", action='" + action + '\''
                + ", username='" + username + '\''
                + '}';
    }
}
