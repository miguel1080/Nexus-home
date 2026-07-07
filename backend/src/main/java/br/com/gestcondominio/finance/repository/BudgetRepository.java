package br.com.gestcondominio.finance.repository;

import br.com.gestcondominio.finance.entities.Budget;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BudgetRepository extends JpaRepository<Budget, Long> {}
