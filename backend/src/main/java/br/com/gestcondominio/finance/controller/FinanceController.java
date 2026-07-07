
package br.com.gestcondominio.finance.controller;

import br.com.gestcondominio.finance.dto.ExpenseRequest;
import br.com.gestcondominio.finance.dto.ExpenseResponse;
import br.com.gestcondominio.finance.services.FinanceService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/finance")
public class FinanceController {
    private final FinanceService financeService;

    public FinanceController(FinanceService financeService) {
        this.financeService = financeService;
    }

    @PostMapping("/expenses")
    public ExpenseResponse createExpense(@Valid @RequestBody ExpenseRequest request) {
        return financeService.createExpense(request);
    }

    @GetMapping("/split-expense")
    public Map<String, Integer> splitExpense(@RequestParam Integer amountCents) {
        return financeService.splitExpenseByPermillage(amountCents);
    }
}
