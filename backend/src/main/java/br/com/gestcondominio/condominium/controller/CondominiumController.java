package br.com.gestcondominio.condominium.controller;

import br.com.gestcondominio.condominium.dto.CondominiumRequest;
import br.com.gestcondominio.condominium.dto.CondominiumResponse;
import br.com.gestcondominio.condominium.services.CondominiumService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/condominiums")
public class CondominiumController {
    private final CondominiumService service;

    public CondominiumController(CondominiumService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CondominiumResponse create(@Valid @RequestBody CondominiumRequest request) {
        return service.create(request);
    }

    @GetMapping
    public List<CondominiumResponse> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public CondominiumResponse getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PutMapping("/{id}")
    public CondominiumResponse update(@PathVariable Long id, @Valid @RequestBody CondominiumRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
