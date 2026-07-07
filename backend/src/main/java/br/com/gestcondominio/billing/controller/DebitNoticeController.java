package br.com.gestcondominio.billing.controller;

import br.com.gestcondominio.billing.dto.DebitNoticeRequest;
import br.com.gestcondominio.billing.dto.DebitNoticeResponse;
import br.com.gestcondominio.billing.services.DebitNoticeService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/debit-notices")
public class DebitNoticeController {
    private final DebitNoticeService service;
    public DebitNoticeController(DebitNoticeService service) { this.service = service; }
    @PostMapping public DebitNoticeResponse create(@Valid @RequestBody DebitNoticeRequest request) { return service.create(request); }
    @PostMapping("/batch") public List<DebitNoticeResponse> generateBatch(@RequestParam Long budgetId, @RequestParam Integer month, @RequestParam Integer dueDay) { return service.generateBatch(budgetId, month, dueDay); }
    @PostMapping("/extra-batch") public List<DebitNoticeResponse> generateExtraBatch(@RequestParam Long subBudgetId, @RequestParam Integer month, @RequestParam Integer dueDay) { return service.generateExtraBatch(subBudgetId, month, dueDay); }
}
