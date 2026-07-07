package br.com.gestcondominio.billing.controller;

import br.com.gestcondominio.billing.dto.ReceiptRequest;
import br.com.gestcondominio.billing.dto.ReceiptResponse;
import br.com.gestcondominio.billing.services.ReceiptService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/receipts")
public class ReceiptController {
    private final ReceiptService receiptService;
    public ReceiptController(ReceiptService receiptService) { this.receiptService = receiptService; }

    @PostMapping
    public ReceiptResponse create(@Valid @RequestBody ReceiptRequest request) {
        return receiptService.createReceipt(request);
    }
}
