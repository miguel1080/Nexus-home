package br.com.gestcondominio.finance.repository;

import br.com.gestcondominio.finance.entities.BudgetCategoryUnit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BudgetCategoryUnitRepository extends JpaRepository<BudgetCategoryUnit, Long> {
    List<BudgetCategoryUnit> findByBudgetCategoryId(Long budgetCategoryId);
}
