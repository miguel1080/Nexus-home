package br.com.gestcondominio.finance.repository;

import br.com.gestcondominio.finance.entities.SubBudgetCategory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SubBudgetCategoryRepository extends JpaRepository<SubBudgetCategory, Long> {
    List<SubBudgetCategory> findBySubBudgetId(Long subBudgetId);
}
