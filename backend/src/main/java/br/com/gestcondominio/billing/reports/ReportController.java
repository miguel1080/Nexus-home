package br.com.gestcondominio.billing.reports;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reports")
public class ReportController {
    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/receipts/{id}.pdf")
    public ResponseEntity<byte[]> receipt(@PathVariable Long id) {
        return pdf(reportService.receiptPdf(id), "receipt-" + id + ".pdf");
    }

    @GetMapping("/debit-notices/{id}.pdf")
    public ResponseEntity<byte[]> debitNotice(@PathVariable Long id) {
        return pdf(reportService.debitNoticePdf(id), "debit-notice-" + id + ".pdf");
    }

    @GetMapping("/budgets/{id}/expense-map.pdf")
    public ResponseEntity<byte[]> expenseMap(@PathVariable Long id) {
        return pdf(reportService.expenseMapPdf(id), "expense-map-" + id + ".pdf");
    }

    @GetMapping("/budgets/{id}/final-report.pdf")
    public ResponseEntity<byte[]> budgetFinalReport(@PathVariable Long id) {
        return pdf(reportService.budgetFinalReportPdf(id), "budget-final-report-" + id + ".pdf");
    }

    @GetMapping("/attendance-sheet.pdf")
    public ResponseEntity<byte[]> attendanceSheet() {
        return pdf(reportService.attendanceSheetPdf(), "attendance-sheet.pdf");
    }

    @GetMapping("/budgets/{id}/account-summary.pdf")
    public ResponseEntity<byte[]> accountSummary(@PathVariable Long id) {
        return pdf(reportService.accountSummaryPdf(id), "account-summary-" + id + ".pdf");
    }

    @GetMapping("/budgets/{id}/summary.pdf")
    public ResponseEntity<byte[]> budgetSummary(@PathVariable Long id) {
        return pdf(reportService.budgetSummaryPdf(id), "budget-summary-" + id + ".pdf");
    }

    @GetMapping("/sub-budgets/{id}/summary.pdf")
    public ResponseEntity<byte[]> subBudgetSummary(@PathVariable Long id) {
        return pdf(reportService.subBudgetSummaryPdf(id), "subbudget-summary-" + id + ".pdf");
    }

    @GetMapping("/receipts-summary.pdf")
    public ResponseEntity<byte[]> receiptSummary(@RequestParam Integer month, @RequestParam Integer year) {
        return pdf(reportService.receiptSummaryPdf(month, year), "receipts-summary-" + month + "-" + year + ".pdf");
    }

    private ResponseEntity<byte[]> pdf(byte[] content, String filename) {
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + filename + "\"")
                .body(content);
    }
}