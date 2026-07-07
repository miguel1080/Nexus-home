package br.com.gestcondominio.operations.incidents.controller;

import br.com.gestcondominio.operations.incidents.dto.OccurrenceRequest;
import br.com.gestcondominio.operations.incidents.dto.OccurrenceResponse;
import br.com.gestcondominio.operations.incidents.services.OccurrenceService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/occurrences")
public class OccurrenceController {

    private final OccurrenceService service;

    public OccurrenceController(OccurrenceService service) { this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OccurrenceResponse create(@Valid @RequestBody OccurrenceRequest request) { return service.create(request); }

    @PutMapping("/{id}")
    public OccurrenceResponse update(@PathVariable Long id, @Valid @RequestBody OccurrenceRequest request) { return service.update(id, request); }

    @GetMapping("/{id}")
    public OccurrenceResponse findById(@PathVariable Long id) { return service.findById(id); }

    @GetMapping
    public List<OccurrenceResponse> findAll() { return service.findAll(); }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
}