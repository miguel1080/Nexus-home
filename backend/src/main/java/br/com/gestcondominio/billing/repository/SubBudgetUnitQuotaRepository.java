package br.com.gestcondominio.billing.repository;

import br.com.gestcondominio.billing.entities.SubBudgetUnitQuota;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SubBudgetUnitQuotaRepository extends JpaRepository<SubBudgetUnitQuota, Long> {
    List<SubBudgetUnitQuota> findBySubBudgetId(Long subBudgetId);
    Optional<SubBudgetUnitQuota> findBySubBudgetIdAndUnitCode(Long subBudgetId, String unitCode);
}
