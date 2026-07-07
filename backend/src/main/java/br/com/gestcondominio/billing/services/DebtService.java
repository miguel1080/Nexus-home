package br.com.gestcondominio.billing.services;

import br.com.gestcondominio.billing.dto.DebtSummaryResponse;
import br.com.gestcondominio.billing.entities.DebitNotice;
import br.com.gestcondominio.billing.entities.ReceiptLine;
import br.com.gestcondominio.billing.repository.DebitNoticeRepository;
import br.com.gestcondominio.billing.repository.ReceiptLineRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DebtService {
    private final DebitNoticeRepository debitNoticeRepository;
    private final ReceiptLineRepository receiptLineRepository;

    public DebtService(DebitNoticeRepository debitNoticeRepository, ReceiptLineRepository receiptLineRepository) {
        this.debitNoticeRepository = debitNoticeRepository;
        this.receiptLineRepository = receiptLineRepository;
    }

    public DebtSummaryResponse summarizeUnitBudget(String unitCode, Long budgetId) {
        List<DebitNotice> notices = debitNoticeRepository.findByUnitCodeAndBudgetId(unitCode, budgetId);
        int billed = notices.stream().mapToInt(DebitNotice::getAmountCents).sum();
        int paid = 0;
        for (DebitNotice notice : notices) {
            paid += receiptLineRepository.findByDebitNoticeId(notice.getId()).stream().mapToInt(ReceiptLine::getPaidCents).sum();
        }
        return new DebtSummaryResponse(unitCode, billed, paid, billed - paid);
    }
}
