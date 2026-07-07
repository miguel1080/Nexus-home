package br.com.gestcondominio.billing.services;

import br.com.gestcondominio.billing.dto.ReceiptRequest;
import br.com.gestcondominio.billing.dto.ReceiptResponse;
import br.com.gestcondominio.billing.entities.DebitNotice;
import br.com.gestcondominio.billing.entities.Receipt;
import br.com.gestcondominio.billing.entities.ReceiptLine;
import br.com.gestcondominio.billing.repository.DebitNoticeRepository;
import br.com.gestcondominio.billing.repository.ReceiptLineRepository;
import br.com.gestcondominio.billing.repository.ReceiptRepository;
import br.com.gestcondominio.billing.reports.ReportService;
import br.com.gestcondominio.condominium.dto.UnitResponse;
import br.com.gestcondominio.condominium.services.UnitService;
import br.com.gestcondominio.notification.services.EmailService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class ReceiptService {
    private static final Logger log = LoggerFactory.getLogger(ReceiptService.class);
    private final ReceiptRepository receiptRepository;
    private final ReceiptLineRepository receiptLineRepository;
    private final DebitNoticeRepository debitNoticeRepository;
    private final UnitService unitService;
    private final ReportService reportService;
    private final EmailService emailService;

    public ReceiptService(ReceiptRepository receiptRepository, ReceiptLineRepository receiptLineRepository,
                          DebitNoticeRepository debitNoticeRepository, UnitService unitService,
                          ReportService reportService, EmailService emailService) {
        this.receiptRepository = receiptRepository;
        this.receiptLineRepository = receiptLineRepository;
        this.debitNoticeRepository = debitNoticeRepository;
        this.unitService = unitService;
        this.reportService = reportService;
        this.emailService = emailService;
    }

    @Transactional
    public ReceiptResponse createReceipt(ReceiptRequest request) {
        Receipt receipt = new Receipt();
        receipt.setReceiptDate(LocalDate.now());
        receipt.setTotalCents(0);
        receipt = receiptRepository.save(receipt);
        int total = 0;
        List<ReceiptResponse.ReceiptLineResponse> lineResponses = new ArrayList<>();
        String unitEmail = null;
        for (ReceiptRequest.ReceiptLineItem input : request.lines()) {
            DebitNotice notice = debitNoticeRepository.findById(input.debitNoticeId()).orElseThrow();
            ReceiptLine line = new ReceiptLine();
            line.setReceipt(receipt);
            line.setDebitNotice(notice);
            line.setPaidCents(input.paidCents());
            line.setDescription(input.description());
            line = receiptLineRepository.save(line);
            if (isNoticeSettled(notice.getId(), notice.getAmountCents())) {
                notice.setSettled(true);
                debitNoticeRepository.save(notice);
            }
            total += input.paidCents();

            if (unitEmail == null) {
                UnitResponse unit = unitService.getByCodeResponse(notice.getUnitCode());
                unitEmail = unit.email();
            }

            lineResponses.add(new ReceiptResponse.ReceiptLineResponse(
                    line.getId(), notice.getId(),
                    line.getPaidCents(), line.getDescription()));
        }
        receipt.setTotalCents(total);
        receipt = receiptRepository.save(receipt);

        sendReceiptEmail(receipt.getId(), unitEmail);

        return new ReceiptResponse(
                receipt.getId(), receipt.getReceiptDate(),
                receipt.getTotalCents(), lineResponses);
    }

    private void sendReceiptEmail(Long receiptId, String email) {
        try {
            byte[] pdf = reportService.receiptPdf(receiptId);
            emailService.sendAttachmentEmail(
                    email,
                    "Recibo #" + receiptId,
                    "Segue em anexo o recibo do pagamento.",
                    pdf,
                    "recibo_" + receiptId + ".pdf");
        } catch (Exception e) {
            log.warn("Failed to send receipt email for receipt {}: {}", receiptId, e.getMessage());
        }
    }

    private boolean isNoticeSettled(Long noticeId, Integer noticeAmountCents) {
        int paid = receiptLineRepository.findByDebitNoticeId(noticeId).stream().mapToInt(ReceiptLine::getPaidCents).sum();
        return paid >= noticeAmountCents;
    }
}