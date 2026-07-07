package br.com.gestcondominio.billing.repository;

import br.com.gestcondominio.billing.entities.UnitQuota;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UnitQuotaRepository extends JpaRepository<UnitQuota, Long> {
    List<UnitQuota> findByBudgetId(Long budgetId);
    Optional<UnitQuota> findByBudgetIdAndUnitCode(Long budgetId, String unitCode);
}
