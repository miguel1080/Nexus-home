package br.com.gestcondominio.billing.repository;

import br.com.gestcondominio.billing.entities.DebitNotice;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DebitNoticeRepository extends JpaRepository<DebitNotice, Long> {
    List<DebitNotice> findByUnitCodeAndBudgetId(String unitCode, Long budgetId);
    boolean existsByBudgetIdAndUnitCodeAndMonth(Long budgetId, String unitCode, Integer month);
    boolean existsByBudgetIdAndSubBudgetIdAndUnitCodeAndMonth(Long budgetId, Long subBudgetId, String unitCode, Integer month);
}
