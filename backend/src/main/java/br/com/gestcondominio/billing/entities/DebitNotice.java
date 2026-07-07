package br.com.gestcondominio.billing.entities;

import br.com.gestcondominio.billing.enums.DebitNoticeType;
import br.com.gestcondominio.core.audit.listener.AuditEntityListener;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name = "debit_notices")
@EntityListeners(AuditEntityListener.class)
public class DebitNotice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "budget_id", nullable = false)
    private Long budgetId;
    @Column(name = "sub_budget_id")
    private Long subBudgetId;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DebitNoticeType type = DebitNoticeType.REGULAR;
    @Column(nullable = false)
    private String unitCode;
    @Column(name = "\"month\"", nullable = false)
    private Integer month;
    @Column(nullable = false)
    private Integer amountCents;
    @Column(nullable = false)
    private Integer totalDebtCents;
    @Column(nullable = false)
    private LocalDate issueDate;
    @Column(nullable = false)
    private LocalDate dueDate;
    @Column(nullable = false)
    private String description;
    @Column(nullable = false)
    private boolean settled;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getBudgetId() {
        return budgetId;
    }

    public void setBudgetId(Long budgetId) {
        this.budgetId = budgetId;
    }

    public Long getSubBudgetId() {
        return subBudgetId;
    }

    public void setSubBudgetId(Long subBudgetId) {
        this.subBudgetId = subBudgetId;
    }

    public DebitNoticeType getType() {
        return type;
    }

    public void setType(DebitNoticeType type) {
        this.type = type;
    }

    public String getUnitCode() {
        return unitCode;
    }

    public void setUnitCode(String unitCode) {
        this.unitCode = unitCode;
    }

    public Integer getMonth() {
        return month;
    }

    public void setMonth(Integer month) {
        this.month = month;
    }

    public Integer getAmountCents() {
        return amountCents;
    }

    public void setAmountCents(Integer amountCents) {
        this.amountCents = amountCents;
    }

    public Integer getTotalDebtCents() {
        return totalDebtCents;
    }

    public void setTotalDebtCents(Integer totalDebtCents) {
        this.totalDebtCents = totalDebtCents;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(LocalDate issueDate) {
        this.issueDate = issueDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isSettled() {
        return settled;
    }

    public void setSettled(boolean settled) {
        this.settled = settled;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof DebitNotice that))
            return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
