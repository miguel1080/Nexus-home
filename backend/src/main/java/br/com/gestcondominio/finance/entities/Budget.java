package br.com.gestcondominio.finance.entities;

import br.com.gestcondominio.finance.enums.BudgetStatus;
import br.com.gestcondominio.core.audit.listener.AuditEntityListener;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name = "budgets")
@EntityListeners(AuditEntityListener.class)
public class Budget {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "\"year\"", nullable = false) private Integer year;
    @Column(nullable = false) private String version;
    @Column(nullable = false) private LocalDate budgetDate;
    @Enumerated(EnumType.STRING) @Column(nullable = false) private BudgetStatus status = BudgetStatus.DRAFT;
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }
    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }
    public LocalDate getBudgetDate() { return budgetDate; }
    public void setBudgetDate(LocalDate budgetDate) { this.budgetDate = budgetDate; }
    public BudgetStatus getStatus() { return status; }
    public void setStatus(BudgetStatus status) { this.status = status; }
    @Override public boolean equals(Object o) { if (this == o) return true; if (!(o instanceof Budget budget)) return false; return Objects.equals(id, budget.id); }
    @Override public int hashCode() { return Objects.hash(id); }
}
