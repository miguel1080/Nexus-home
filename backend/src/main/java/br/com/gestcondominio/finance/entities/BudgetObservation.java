package br.com.gestcondominio.finance.entities;

import br.com.gestcondominio.core.audit.listener.AuditEntityListener;
import jakarta.persistence.*;
import java.util.Objects;

@Entity
@Table(name = "budget_observations", uniqueConstraints = @UniqueConstraint(columnNames = {"budget_id", "unit_code"}))
@EntityListeners(AuditEntityListener.class)
public class BudgetObservation {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "budget_id", nullable = false)
    private Budget budget;
    @Column(nullable = false) private String unitCode;
    @Column(nullable = false, length = 500) private String description;
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Budget getBudget() { return budget; }
    public void setBudget(Budget budget) { this.budget = budget; }
    public String getUnitCode() { return unitCode; }
    public void setUnitCode(String unitCode) { this.unitCode = unitCode; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    @Override public boolean equals(Object o) { if (this == o) return true; if (!(o instanceof BudgetObservation that)) return false; return Objects.equals(id, that.id); }
    @Override public int hashCode() { return Objects.hash(id); }
}
