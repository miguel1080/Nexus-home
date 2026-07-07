package br.com.gestcondominio.billing.repository;

import br.com.gestcondominio.billing.entities.ReceiptLine;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReceiptLineRepository extends JpaRepository<ReceiptLine, Long> {
    List<ReceiptLine> findByDebitNoticeId(Long debitNoticeId);
    List<ReceiptLine> findByReceiptId(Long receiptId);
}
