package br.com.gestcondominio.billing.entities;

import br.com.gestcondominio.core.audit.listener.AuditEntityListener;
import jakarta.persistence.*;
import java.util.Objects;

@Entity
@Table(name = "sub_budget_unit_quotas", uniqueConstraints = @UniqueConstraint(columnNames = {"sub_budget_id", "unit_code"}))
@EntityListeners(AuditEntityListener.class)
public class SubBudgetUnitQuota {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "sub_budget_id", nullable = false)
    private Long subBudgetId;
    @Column(nullable = false) private String unitCode;
    @Column(nullable = false) private Integer monthlyCents;
    @Column(nullable = false) private Integer annualCents;
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getSubBudgetId() { return subBudgetId; }
    public void setSubBudgetId(Long subBudgetId) { this.subBudgetId = subBudgetId; }
    public String getUnitCode() { return unitCode; }
    public void setUnitCode(String unitCode) { this.unitCode = unitCode; }
    public Integer getMonthlyCents() { return monthlyCents; }
    public void setMonthlyCents(Integer monthlyCents) { this.monthlyCents = monthlyCents; }
    public Integer getAnnualCents() { return annualCents; }
    public void setAnnualCents(Integer annualCents) { this.annualCents = annualCents; }
    @Override public boolean equals(Object o) { if (this == o) return true; if (!(o instanceof SubBudgetUnitQuota that)) return false; return Objects.equals(id, that.id); }
    @Override public int hashCode() { return Objects.hash(id); }
}
