package br.com.gestcondominio.billing.entities;

import br.com.gestcondominio.core.audit.listener.AuditEntityListener;
import jakarta.persistence.*;

@Entity
@Table(name = "unit_quotas", uniqueConstraints = @UniqueConstraint(columnNames = {"budget_id", "unit_code"}))
@EntityListeners(AuditEntityListener.class)
public class UnitQuota {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "budget_id", nullable = false)
    private Long budgetId;
    @Column(nullable = false)
    private String unitCode;
    @Column(nullable = false)
    private Integer monthlyCents;
    @Column(nullable = false)
    private Integer annualCents;
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getBudgetId() { return budgetId; }
    public void setBudgetId(Long budgetId) { this.budgetId = budgetId; }
    public String getUnitCode() { return unitCode; }
    public void setUnitCode(String unitCode) { this.unitCode = unitCode; }
    public Integer getMonthlyCents() { return monthlyCents; }
    public void setMonthlyCents(Integer monthlyCents) { this.monthlyCents = monthlyCents; }
    public Integer getAnnualCents() { return annualCents; }
    public void setAnnualCents(Integer annualCents) { this.annualCents = annualCents; }
}
