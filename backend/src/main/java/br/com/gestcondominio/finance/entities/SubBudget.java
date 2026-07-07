package br.com.gestcondominio.finance.entities;

import br.com.gestcondominio.core.audit.listener.AuditEntityListener;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name = "sub_budgets")
@EntityListeners(AuditEntityListener.class)
public class SubBudget {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "budget_id", nullable = false)
    private Budget budget;
    @Column(nullable = false) private String name;
    @Column(nullable = false) private LocalDate budgetDate;
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Budget getBudget() { return budget; }
    public void setBudget(Budget budget) { this.budget = budget; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public LocalDate getBudgetDate() { return budgetDate; }
    public void setBudgetDate(LocalDate budgetDate) { this.budgetDate = budgetDate; }
    @Override public boolean equals(Object o) { if (this == o) return true; if (!(o instanceof SubBudget that)) return false; return Objects.equals(id, that.id); }
    @Override public int hashCode() { return Objects.hash(id); }
}
