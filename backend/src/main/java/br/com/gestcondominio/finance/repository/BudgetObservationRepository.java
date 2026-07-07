package br.com.gestcondominio.finance.repository;

import br.com.gestcondominio.finance.entities.BudgetObservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BudgetObservationRepository extends JpaRepository<BudgetObservation, Long> {
    List<BudgetObservation> findByBudgetId(Long budgetId);
}
