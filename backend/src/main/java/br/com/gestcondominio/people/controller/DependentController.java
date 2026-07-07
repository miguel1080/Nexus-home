package br.com.gestcondominio.people.controller;

import br.com.gestcondominio.people.dto.DependentRequest;
import br.com.gestcondominio.people.dto.DependentResponse;
import br.com.gestcondominio.people.services.DependentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dependents")
public class DependentController {

    private final DependentService service;

    public DependentController(DependentService service) { this.service = service; }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public DependentResponse create(@Valid @RequestBody DependentRequest request) { return service.create(request); }

    @PutMapping("/{id}")
    public DependentResponse update(@PathVariable Long id, @Valid @RequestBody DependentRequest request) { return service.update(id, request); }

    @GetMapping("/{id}")
    public DependentResponse findById(@PathVariable Long id) { return service.findById(id); }

    @GetMapping
    public List<DependentResponse> findAll() { return service.findAll(); }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
}