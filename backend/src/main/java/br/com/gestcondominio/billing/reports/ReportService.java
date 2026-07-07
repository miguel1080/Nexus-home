package br.com.gestcondominio.billing.reports;

import br.com.gestcondominio.billing.entities.DebitNotice;
import br.com.gestcondominio.billing.entities.Receipt;
import br.com.gestcondominio.billing.entities.ReceiptLine;
import br.com.gestcondominio.billing.entities.SubBudgetUnitQuota;
import br.com.gestcondominio.billing.repository.DebitNoticeRepository;
import br.com.gestcondominio.billing.repository.ReceiptLineRepository;
import br.com.gestcondominio.billing.repository.ReceiptRepository;
import br.com.gestcondominio.billing.repository.SubBudgetUnitQuotaRepository;
import br.com.gestcondominio.billing.reports.dto.*;
import br.com.gestcondominio.condominium.dto.UnitResponse;
import br.com.gestcondominio.condominium.services.UnitService;
import br.com.gestcondominio.core.exceptions.DomainException;
import br.com.gestcondominio.core.utils.MoneyToWordsConverter;
import br.com.gestcondominio.finance.dto.BudgetCategoryResponse;
import br.com.gestcondominio.finance.dto.BudgetResponse;
import br.com.gestcondominio.finance.dto.ExpenseResponse;
import br.com.gestcondominio.finance.entities.Expense;
import br.com.gestcondominio.finance.repository.ExpenseRepository;
import br.com.gestcondominio.finance.services.FinanceCatalogService;
import br.com.gestcondominio.finance.services.FinanceService;
import br.com.gestcondominio.storage.entities.DocumentFile;
import br.com.gestcondominio.storage.repository.DocumentFileRepository;
import br.com.gestcondominio.storage.services.StorageService;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.TextStyle;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ReportService {
    private final ReceiptRepository receiptRepository;
    private final ReceiptLineRepository receiptLineRepository;
    private final DebitNoticeRepository debitNoticeRepository;
    private final FinanceService financeService;
    private final FinanceCatalogService financeCatalogService;
    private final MoneyToWordsConverter moneyToWordsConverter;
    private final StorageService storageService;
    private final DocumentFileRepository documentFileRepository;
    private final UnitService unitService;
    private final ExpenseRepository expenseRepository;
    private final SubBudgetUnitQuotaRepository subBudgetUnitQuotaRepository;

    public ReportService(ReceiptRepository receiptRepository, ReceiptLineRepository receiptLineRepository,
                         DebitNoticeRepository debitNoticeRepository, FinanceService financeService,
                         FinanceCatalogService financeCatalogService, MoneyToWordsConverter moneyToWordsConverter,
                         StorageService storageService, DocumentFileRepository documentFileRepository,
                         UnitService unitService, ExpenseRepository expenseRepository,
                         SubBudgetUnitQuotaRepository subBudgetUnitQuotaRepository) {
        this.receiptRepository = receiptRepository;
        this.receiptLineRepository = receiptLineRepository;
        this.debitNoticeRepository = debitNoticeRepository;
        this.financeService = financeService;
        this.financeCatalogService = financeCatalogService;
        this.moneyToWordsConverter = moneyToWordsConverter;
        this.storageService = storageService;
        this.documentFileRepository = documentFileRepository;
        this.unitService = unitService;
        this.expenseRepository = expenseRepository;
        this.subBudgetUnitQuotaRepository = subBudgetUnitQuotaRepository;
    }

    public byte[] receiptPdf(Long receiptId) {
        Receipt receipt = receiptRepository.findById(receiptId)
                .orElseThrow(() -> new DomainException("Receipt not found: " + receiptId));
        List<ReceiptLine> lines = receiptLineRepository.findByReceiptId(receiptId);
        String linesDesc = lines.stream().map(ReceiptLine::getDescription).collect(Collectors.joining("; "));

        ReceiptReportData data = new ReceiptReportData(
                receipt.getId(), receipt.getReceiptDate(),
                receipt.getTotalCents(), linesDesc);

        Map<String, Object> params = new HashMap<>();
        params.put("TITLE", "Recibo #" + receiptId);
        params.put("TOTAL_EXTENSO", moneyToWordsConverter.convert(receipt.getTotalCents()));
        byte[] pdf = render("reports/receipt.jrxml", params, List.of(data));
        archiveDocument(pdf, "recibo_" + receiptId, "RECEIPT");
        return pdf;
    }

    public byte[] debitNoticePdf(Long debitNoticeId) {
        DebitNotice notice = debitNoticeRepository.findById(debitNoticeId)
                .orElseThrow(() -> new DomainException("Debit notice not found: " + debitNoticeId));

        DebitNoticeReportData data = new DebitNoticeReportData(
                notice.getId(), notice.getUnitCode(), notice.getMonth(),
                notice.getAmountCents(), notice.getTotalDebtCents(),
                notice.getIssueDate(), notice.getDueDate(),
                notice.getDescription(), notice.isSettled());

        Map<String, Object> params = new HashMap<>();
        params.put("TITLE", "Aviso de Debito #" + debitNoticeId);
        byte[] pdf = render("reports/debit_notice.jrxml", params, List.of(data));
        archiveDocument(pdf, "debito_" + debitNoticeId, "DEBIT_NOTICE");
        return pdf;
    }

    public byte[] expenseMapPdf(Long budgetId) {
        BudgetResponse budget = financeService.getBudgetResponse(budgetId);
        List<BudgetCategoryResponse> categories = financeCatalogService.findBudgetCategories(budgetId);
        List<ExpenseResponse> expenses = financeService.findExpensesByBudgetId(budgetId);

        Map<Long, Integer> actualByCategory = new HashMap<>();
        for (ExpenseResponse exp : expenses) {
            actualByCategory.merge(exp.categoryId(), exp.amountCents(), Integer::sum);
        }

        List<ExpenseMapItemData> items = new ArrayList<>();
        for (BudgetCategoryResponse cat : categories) {
            int actual = actualByCategory.getOrDefault(cat.categoryId(), 0);
            items.add(new ExpenseMapItemData(cat.categoryName(), cat.amountCents(), actual));
        }

        Map<String, Object> params = new HashMap<>();
        params.put("TITLE", "Mapa de Despesas - " + budget.year() + " v" + budget.version());
        params.put("budgetYear", budget.year());
        params.put("budgetVersion", budget.version());
        return render("reports/expense_map.jrxml", params, items);
    }

    public byte[] budgetFinalReportPdf(Long budgetId) {
        BudgetResponse budget = financeService.getBudgetResponse(budgetId);
        List<BudgetCategoryResponse> categories = financeCatalogService.findBudgetCategories(budgetId);
        List<ExpenseResponse> expenses = financeService.findExpensesByBudgetId(budgetId);

        int totalBudgeted = categories.stream().mapToInt(BudgetCategoryResponse::amountCents).sum();
        int totalExpensed = expenses.stream().mapToInt(ExpenseResponse::amountCents).sum();

        BudgetFinalReportData summary = new BudgetFinalReportData(
                budget.year(), budget.version(),
                totalBudgeted, totalExpensed,
                totalBudgeted - totalExpensed, budget.status());

        Map<Long, Integer> actualByCategory = new HashMap<>();
        for (ExpenseResponse exp : expenses) {
            actualByCategory.merge(exp.categoryId(), exp.amountCents(), Integer::sum);
        }

        List<BudgetCategorySummaryData> details = new ArrayList<>();
        for (BudgetCategoryResponse cat : categories) {
            int actual = actualByCategory.getOrDefault(cat.categoryId(), 0);
            details.add(new BudgetCategorySummaryData(cat.categoryName(), cat.amountCents(), actual));
        }

        Map<String, Object> params = new HashMap<>();
        params.put("TITLE", "Relatorio Final de Orcamento - " + budget.year() + " v" + budget.version());
        params.put("categories", new JRBeanCollectionDataSource(details));
        return render("reports/budget_final_report.jrxml", params, List.of(summary));
    }

    public byte[] attendanceSheetPdf() {
        List<UnitResponse> units = unitService.findActiveUnitResponses();
        List<AttendanceSheetData> data = units.stream()
                .map(u -> new AttendanceSheetData(u.code(), u.residentName(), ""))
                .toList();

        Map<String, Object> params = new HashMap<>();
        params.put("TITLE", "Folha de Presencas - Assembleia");
        return render("reports/attendance_sheet.jrxml", params, data);
    }

    public byte[] accountSummaryPdf(Long budgetId) {
        BudgetResponse budget = financeService.getBudgetResponse(budgetId);
        int year = budget.year();

        LocalDate jan1 = LocalDate.of(year, 1, 1);
        LocalDate dec31 = LocalDate.of(year, 12, 31);

        List<Receipt> receipts = receiptRepository.findByReceiptDateBetween(jan1, dec31);
        List<Expense> expenses = expenseRepository.findByBudgetId(budgetId);

        List<AccountSummaryData> data = new ArrayList<>();
        String[] monthNames = {"Janeiro", "Fevereiro", "Marco", "Abril", "Maio", "Junho",
                "Julho", "Agosto", "Setembro", "Outubro", "Novembro", "Dezembro"};

        for (int m = 1; m <= 12; m++) {
            int month = m;
            int rev = receipts.stream()
                    .filter(r -> r.getReceiptDate().getMonthValue() == month)
                    .mapToInt(Receipt::getTotalCents).sum();
            int exp = expenses.stream()
                    .filter(e -> e.getExpenseDate().getMonthValue() == month)
                    .mapToInt(Expense::getAmountCents).sum();
            data.add(new AccountSummaryData(monthNames[m - 1], rev, exp, rev - exp));
        }

        Map<String, Object> params = new HashMap<>();
        params.put("TITLE", "Resumo de Contas - " + year);
        return render("reports/account_summary.jrxml", params, data);
    }

    public byte[] budgetSummaryPdf(Long budgetId) {
        BudgetResponse budget = financeService.getBudgetResponse(budgetId);
        List<BudgetCategoryResponse> categories = financeCatalogService.findBudgetCategories(budgetId);
        List<BudgetSummaryData> data = categories.stream()
                .map(c -> new BudgetSummaryData(c.categoryName(), c.amountCents()))
                .toList();

        Map<String, Object> params = new HashMap<>();
        params.put("TITLE", "Resumo do Orcamento - " + budget.year() + " v" + budget.version());
        return render("reports/budget_summary.jrxml", params, data);
    }

    public byte[] subBudgetSummaryPdf(Long subBudgetId) {
        var subBudget = financeCatalogService.getSubBudgetResponse(subBudgetId);
        List<SubBudgetUnitQuota> quotas = subBudgetUnitQuotaRepository.findBySubBudgetId(subBudgetId);
        List<SubBudgetSummaryData> data = quotas.stream()
                .map(q -> new SubBudgetSummaryData(subBudget.name(), q.getUnitCode(), q.getAnnualCents()))
                .toList();

        Map<String, Object> params = new HashMap<>();
        params.put("TITLE", "Resumo do Sub-Orcamento - " + subBudget.name());
        return render("reports/subbudget_summary.jrxml", params, data);
    }

    public byte[] receiptSummaryPdf(Integer month, Integer year) {
        LocalDate start = LocalDate.of(year, month, 1);
        LocalDate end = start.withDayOfMonth(start.lengthOfMonth());
        List<Receipt> receipts = receiptRepository.findByReceiptDateBetween(start, end);
        String monthName = start.getMonth().getDisplayName(TextStyle.FULL, new Locale("pt", "BR"));

        List<ReceiptSummaryData> data = new ArrayList<>();
        for (Receipt r : receipts) {
            String unitCode = resolveUnitCode(r);
            data.add(new ReceiptSummaryData(r.getId(), r.getReceiptDate(), unitCode, r.getTotalCents(), "Pago"));
        }

        Map<String, Object> params = new HashMap<>();
        params.put("TITLE", "Resumo de Recebimentos - " + monthName + "/" + year);
        return render("reports/receipt_summary.jrxml", params, data);
    }

    private String resolveUnitCode(Receipt receipt) {
        List<ReceiptLine> lines = receiptLineRepository.findByReceiptId(receipt.getId());
        if (lines.isEmpty()) return "-";
        DebitNotice notice = lines.get(0).getDebitNotice();
        return notice != null ? notice.getUnitCode() : "-";
    }

    private void archiveDocument(byte[] pdf, String fileName, String docType) {
        try {
            String unitCode = "SYSTEM";
            String filePath = storageService.storeFile(pdf, unitCode, docType);
            DocumentFile doc = new DocumentFile();
            doc.setFilePath(filePath);
            doc.setFileName(fileName + ".pdf");
            doc.setDocumentType(docType);
            doc.setUnitCode(unitCode);
            doc.setCreationDate(LocalDateTime.now());
            documentFileRepository.save(doc);
        } catch (Exception e) {
        }
    }

    private byte[] render(String template, Map<String, Object> params, List<?> data) {
        try (InputStream inputStream = new ClassPathResource(template).getInputStream()) {
            JasperReport report = JasperCompileManager.compileReport(inputStream);
            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(data);
            Map<String, Object> parameters = new HashMap<>(params);
            JasperPrint print = JasperFillManager.fillReport(report, parameters, dataSource);
            return JasperExportManager.exportReportToPdf(print);
        } catch (Exception ex) {
            throw new DomainException("Could not render report: " + ex.getMessage());
        }
    }
}