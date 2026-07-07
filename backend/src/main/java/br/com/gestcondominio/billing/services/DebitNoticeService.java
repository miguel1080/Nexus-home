package br.com.gestcondominio.billing.services;

import br.com.gestcondominio.billing.dto.DebitNoticeRequest;
import br.com.gestcondominio.billing.dto.DebitNoticeResponse;
import br.com.gestcondominio.billing.entities.DebitNotice;
import br.com.gestcondominio.billing.entities.SubBudgetUnitQuota;
import br.com.gestcondominio.billing.entities.UnitQuota;
import br.com.gestcondominio.billing.enums.DebitNoticeType;
import br.com.gestcondominio.billing.repository.DebitNoticeRepository;
import br.com.gestcondominio.billing.repository.SubBudgetUnitQuotaRepository;
import br.com.gestcondominio.billing.repository.UnitQuotaRepository;
import br.com.gestcondominio.billing.reports.ReportService;
import br.com.gestcondominio.condominium.dto.UnitResponse;
import br.com.gestcondominio.condominium.services.UnitService;
import br.com.gestcondominio.core.exceptions.DomainException;
import br.com.gestcondominio.finance.dto.BudgetResponse;
import br.com.gestcondominio.finance.dto.SubBudgetResponse;
import br.com.gestcondominio.finance.services.FinanceCatalogService;
import br.com.gestcondominio.finance.services.FinanceService;
import br.com.gestcondominio.notification.services.EmailService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class DebitNoticeService {
    private static final Logger log = LoggerFactory.getLogger(DebitNoticeService.class);
    private final DebitNoticeRepository repository;
    private final UnitQuotaRepository unitQuotaRepository;
    private final SubBudgetUnitQuotaRepository subBudgetUnitQuotaRepository;
    private final UnitService unitService;
    private final FinanceService financeService;
    private final FinanceCatalogService financeCatalogService;
    private final ReportService reportService;
    private final EmailService emailService;

    public DebitNoticeService(DebitNoticeRepository repository, UnitQuotaRepository unitQuotaRepository,
                              SubBudgetUnitQuotaRepository subBudgetUnitQuotaRepository, UnitService unitService,
                              FinanceService financeService, FinanceCatalogService financeCatalogService,
                              ReportService reportService, EmailService emailService) {
        this.repository = repository;
        this.unitQuotaRepository = unitQuotaRepository;
        this.subBudgetUnitQuotaRepository = subBudgetUnitQuotaRepository;
        this.unitService = unitService;
        this.financeService = financeService;
        this.financeCatalogService = financeCatalogService;
        this.reportService = reportService;
        this.emailService = emailService;
    }

    @Transactional
    public DebitNoticeResponse create(DebitNoticeRequest request) {
        unitService.getByCode(request.unitCode());
        DebitNotice notice = new DebitNotice();
        notice.setBudgetId(request.budgetId());
        if (request.subBudgetId() != null) {
            notice.setSubBudgetId(request.subBudgetId());
        }
        notice.setType(DebitNoticeType.valueOf(request.type()));
        notice.setUnitCode(request.unitCode());
        notice.setMonth(request.month());
        notice.setAmountCents(request.amountCents());
        notice.setIssueDate(request.issueDate());
        notice.setDueDate(request.dueDate());
        notice.setDescription(request.description());
        notice.setSettled(false);
        return toResponse(save(notice));
    }

    @Transactional
    public DebitNotice save(DebitNotice notice) {
        unitService.getByCode(notice.getUnitCode());
        List<DebitNotice> existing = repository.findByUnitCodeAndBudgetId(notice.getUnitCode(), notice.getBudgetId());
        int totalExisting = existing.stream().mapToInt(DebitNotice::getAmountCents).sum();
        notice.setTotalDebtCents(totalExisting + notice.getAmountCents());
        return repository.save(notice);
    }

    @Transactional
    public List<DebitNoticeResponse> generateBatch(Long budgetId, Integer month, Integer dueDay) {
        BudgetResponse budget = financeService.getBudgetResponse(budgetId);
        List<DebitNoticeResponse> generated = new ArrayList<>();
        for (UnitResponse unit : unitService.findActiveUnitResponses()) {
            if (repository.existsByBudgetIdAndUnitCodeAndMonth(budgetId, unit.code(), month)) {
                continue;
            }
            UnitQuota quota = unitQuotaRepository.findByBudgetIdAndUnitCode(budgetId, unit.code())
                    .orElseThrow(() -> new DomainException("Quota not calculated for unit " + unit.code()));
            int amount = month == 12 ? quota.getAnnualCents() - (quota.getMonthlyCents() * 11) : quota.getMonthlyCents();
            DebitNotice notice = new DebitNotice();
            notice.setBudgetId(budgetId);
            notice.setUnitCode(unit.code());
            notice.setMonth(month);
            notice.setIssueDate(LocalDate.now());
            notice.setDueDate(LocalDate.of(budget.year(), month, dueDay));
            notice.setDescription("Aviso de Debito relativo ao mes " + month + " do orcamento " + budget.year());
            notice.setType(DebitNoticeType.REGULAR);
            notice.setAmountCents(amount);
            notice.setSettled(false);
            DebitNotice saved = save(notice);
            generated.add(toResponse(saved));
            sendDebitNoticeEmail(saved, unit);
        }
        return generated;
    }

    @Transactional
    public List<DebitNoticeResponse> generateExtraBatch(Long subBudgetId, Integer month, Integer dueDay) {
        SubBudgetResponse subBudget = financeCatalogService.getSubBudgetResponse(subBudgetId);
        BudgetResponse budget = financeService.getBudgetResponse(subBudget.budgetId());
        List<DebitNoticeResponse> generated = new ArrayList<>();
        for (UnitResponse unit : unitService.findActiveUnitResponses()) {
            if (repository.existsByBudgetIdAndSubBudgetIdAndUnitCodeAndMonth(budget.id(), subBudgetId, unit.code(), month)) {
                continue;
            }
            SubBudgetUnitQuota quota = subBudgetUnitQuotaRepository.findBySubBudgetIdAndUnitCode(subBudgetId, unit.code())
                    .orElseThrow(() -> new DomainException("Sub budget quota not calculated for unit " + unit.code()));
            int amount = month == 12 ? quota.getAnnualCents() - (quota.getMonthlyCents() * 11) : quota.getMonthlyCents();
            DebitNotice notice = new DebitNotice();
            notice.setBudgetId(budget.id());
            notice.setSubBudgetId(subBudgetId);
            notice.setType(DebitNoticeType.EXTRA);
            notice.setUnitCode(unit.code());
            notice.setMonth(month);
            notice.setIssueDate(LocalDate.now());
            notice.setDueDate(LocalDate.of(budget.year(), month, dueDay));
            notice.setDescription("Aviso extra relativo ao mes " + month + " do suborcamento " + subBudget.name());
            notice.setAmountCents(amount);
            notice.setSettled(false);
            DebitNotice saved = save(notice);
            generated.add(toResponse(saved));
            sendDebitNoticeEmail(saved, unit);
        }
        return generated;
    }

    private void sendDebitNoticeEmail(DebitNotice notice, UnitResponse unit) {
        try {
            byte[] pdf = reportService.debitNoticePdf(notice.getId());
            emailService.sendAttachmentEmail(
                    unit.email(),
                    "Aviso de Debito #" + notice.getId(),
                    "Segue em anexo o aviso de debito referente ao mes " + notice.getMonth() + ".",
                    pdf,
                    "debito_" + notice.getId() + ".pdf");
        } catch (Exception e) {
            log.warn("Failed to send debit notice email for unit {}: {}", unit.code(), e.getMessage());
        }
    }

    private DebitNoticeResponse toResponse(DebitNotice notice) {
        Integer budgetYear = null;
        if (notice.getBudgetId() != null) {
            BudgetResponse budget = financeService.getBudgetResponse(notice.getBudgetId());
            budgetYear = budget.year();
        }
        Long resolvedSubBudgetId = null;
        String subBudgetName = null;
        if (notice.getSubBudgetId() != null) {
            resolvedSubBudgetId = notice.getSubBudgetId();
            SubBudgetResponse subBudget = financeCatalogService.getSubBudgetResponse(notice.getSubBudgetId());
            subBudgetName = subBudget.name();
        }
        return new DebitNoticeResponse(
                notice.getId(), notice.getBudgetId(), budgetYear,
                resolvedSubBudgetId, subBudgetName,
                notice.getType().name(), notice.getUnitCode(),
                notice.getMonth(), notice.getAmountCents(),
                notice.getTotalDebtCents(), notice.getIssueDate(),
                notice.getDueDate(), notice.getDescription(),
                notice.isSettled());
    }
}
