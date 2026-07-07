package br.com.gestcondominio.finance.repository;

import br.com.gestcondominio.finance.entities.BudgetUnit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BudgetUnitRepository extends JpaRepository<BudgetUnit, Long> {
    List<BudgetUnit> findByBudgetId(Long budgetId);
}
