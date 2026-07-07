package br.com.gestcondominio.finance.entities;

import br.com.gestcondominio.core.audit.listener.AuditEntityListener;
import jakarta.persistence.*;
import java.util.Objects;

@Entity
@Table(name = "sub_budget_categories")
@EntityListeners(AuditEntityListener.class)
public class SubBudgetCategory {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "sub_budget_id", nullable = false)
    private SubBudget subBudget;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "category_id", nullable = false)
    private ExpenseCategory category;
    @Column(nullable = false) private String description;
    @Column(nullable = false) private Integer amountCents;
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public SubBudget getSubBudget() { return subBudget; }
    public void setSubBudget(SubBudget subBudget) { this.subBudget = subBudget; }
    public ExpenseCategory getCategory() { return category; }
    public void setCategory(ExpenseCategory category) { this.category = category; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Integer getAmountCents() { return amountCents; }
    public void setAmountCents(Integer amountCents) { this.amountCents = amountCents; }
    @Override public boolean equals(Object o) { if (this == o) return true; if (!(o instanceof SubBudgetCategory that)) return false; return Objects.equals(id, that.id); }
    @Override public int hashCode() { return Objects.hash(id); }
}
