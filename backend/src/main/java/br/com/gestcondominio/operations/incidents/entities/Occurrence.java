package br.com.gestcondominio.operations.incidents.entities;

import br.com.gestcondominio.core.audit.listener.AuditEntityListener;
import br.com.gestcondominio.operations.incidents.enums.TypeOccurrance;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "occurrences")
@EntityListeners(AuditEntityListener.class)
public class Occurrence {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String description;

    @Column(nullable = false)
    private LocalDate vality;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TypeOccurrance type;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public LocalDate getVality() { return vality; }
    public void setVality(LocalDate vality) { this.vality = vality; }
    public TypeOccurrance getType() { return type; }
    public void setType(TypeOccurrance type) { this.type = type; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    @Override public boolean equals(Object o) { if (this == o) return true; if (!(o instanceof Occurrence that)) return false; return Objects.equals(id, that.id); }
    @Override public int hashCode() { return Objects.hash(id); }
}
