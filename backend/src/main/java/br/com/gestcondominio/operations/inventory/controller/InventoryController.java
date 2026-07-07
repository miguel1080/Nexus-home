package br.com.gestcondominio.operations.inventory.controller;

import br.com.gestcondominio.operations.inventory.dto.InventoryRequest;
import br.com.gestcondominio.operations.inventory.dto.InventoryResponse;
import br.com.gestcondominio.operations.inventory.services.InventoryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventories")
public class InventoryController {

    private final InventoryService service;

    public InventoryController(InventoryService service) { this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public InventoryResponse create(@Valid @RequestBody InventoryRequest request) { return service.create(request); }

    @PutMapping("/{id}")
    public InventoryResponse update(@PathVariable Long id, @Valid @RequestBody InventoryRequest request) { return service.update(id, request); }

    @GetMapping("/{id}")
    public InventoryResponse findById(@PathVariable Long id) { return service.findById(id); }

    @GetMapping
    public List<InventoryResponse> findAll() { return service.findAll(); }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
}