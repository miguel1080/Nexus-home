package br.com.gestcondominio.operations.inventory.controller;

import br.com.gestcondominio.operations.inventory.dto.ItemInventoryRequest;
import br.com.gestcondominio.operations.inventory.dto.ItemInventoryResponse;
import br.com.gestcondominio.operations.inventory.services.ItemInventoryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/item-inventories")
public class ItemInventoryController {

    private final ItemInventoryService service;

    public ItemInventoryController(ItemInventoryService service) { this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ItemInventoryResponse create(@Valid @RequestBody ItemInventoryRequest request) { return service.create(request); }

    @PutMapping("/{id}")
    public ItemInventoryResponse update(@PathVariable Long id, @Valid @RequestBody ItemInventoryRequest request) { return service.update(id, request); }

    @GetMapping("/{id}")
    public ItemInventoryResponse findById(@PathVariable Long id) { return service.findById(id); }

    @GetMapping
    public List<ItemInventoryResponse> findAll() { return service.findAll(); }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
}