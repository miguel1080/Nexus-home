package br.com.gestcondominio.finance.repository;

import br.com.gestcondominio.finance.entities.SubBudgetCategoryUnit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SubBudgetCategoryUnitRepository extends JpaRepository<SubBudgetCategoryUnit, Long> {
    List<SubBudgetCategoryUnit> findBySubBudgetCategoryId(Long subBudgetCategoryId);
}
