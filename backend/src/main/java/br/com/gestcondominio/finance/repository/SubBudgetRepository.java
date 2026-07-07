package br.com.gestcondominio.finance.repository;

import br.com.gestcondominio.finance.entities.SubBudget;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SubBudgetRepository extends JpaRepository<SubBudget, Long> {
    List<SubBudget> findByBudgetId(Long budgetId);
}
