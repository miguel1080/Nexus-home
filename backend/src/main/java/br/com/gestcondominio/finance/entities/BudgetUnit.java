package br.com.gestcondominio.finance.entities;

import br.com.gestcondominio.core.audit.listener.AuditEntityListener;
import jakarta.persistence.*;
import java.util.Objects;

@Entity
@Table(name = "budget_units", uniqueConstraints = @UniqueConstraint(columnNames = {"budget_id", "unit_code"}))
@EntityListeners(AuditEntityListener.class)
public class BudgetUnit {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "budget_id", nullable = false)
    private Budget budget;
    @Column(nullable = false) private String unitCode;
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Budget getBudget() { return budget; }
    public void setBudget(Budget budget) { this.budget = budget; }
    public String getUnitCode() { return unitCode; }
    public void setUnitCode(String unitCode) { this.unitCode = unitCode; }
    @Override public boolean equals(Object o) { if (this == o) return true; if (!(o instanceof BudgetUnit that)) return false; return Objects.equals(id, that.id); }
    @Override public int hashCode() { return Objects.hash(id); }
}
