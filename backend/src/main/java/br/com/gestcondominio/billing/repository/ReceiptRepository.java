package br.com.gestcondominio.billing.repository;

import br.com.gestcondominio.billing.entities.Receipt;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ReceiptRepository extends JpaRepository<Receipt, Long> {
    List<Receipt> findByReceiptDateBetween(LocalDate start, LocalDate end);
}
