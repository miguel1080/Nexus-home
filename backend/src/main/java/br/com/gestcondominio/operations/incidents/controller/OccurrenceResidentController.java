package br.com.gestcondominio.operations.incidents.controller;

import br.com.gestcondominio.operations.incidents.dto.OccurrenceResidentRequest;
import br.com.gestcondominio.operations.incidents.dto.OccurrenceResidentResponse;
import br.com.gestcondominio.operations.incidents.services.OccurrenceResidentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/occurrence-residents")
public class OccurrenceResidentController {

    private final OccurrenceResidentService service;

    public OccurrenceResidentController(OccurrenceResidentService service) { this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OccurrenceResidentResponse create(@Valid @RequestBody OccurrenceResidentRequest request) { return service.create(request); }

    @GetMapping("/{id}")
    public OccurrenceResidentResponse findById(@PathVariable Long id) { return service.findById(id); }

    @GetMapping
    public List<OccurrenceResidentResponse> findAll() { return service.findAll(); }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
}