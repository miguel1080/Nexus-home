package br.com.gestcondominio.finance.entities;

import br.com.gestcondominio.core.audit.listener.AuditEntityListener;
import jakarta.persistence.*;
import java.util.Objects;

@Entity
@Table(name = "sub_budget_category_units", uniqueConstraints = @UniqueConstraint(columnNames = {"sub_budget_category_id", "unit_code"}))
@EntityListeners(AuditEntityListener.class)
public class SubBudgetCategoryUnit {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "sub_budget_category_id", nullable = false)
    private SubBudgetCategory subBudgetCategory;
    @Column(nullable = false) private String unitCode;
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public SubBudgetCategory getSubBudgetCategory() { return subBudgetCategory; }
    public void setSubBudgetCategory(SubBudgetCategory subBudgetCategory) { this.subBudgetCategory = subBudgetCategory; }
    public String getUnitCode() { return unitCode; }
    public void setUnitCode(String unitCode) { this.unitCode = unitCode; }
    @Override public boolean equals(Object o) { if (this == o) return true; if (!(o instanceof SubBudgetCategoryUnit that)) return false; return Objects.equals(id, that.id); }
    @Override public int hashCode() { return Objects.hash(id); }
}
