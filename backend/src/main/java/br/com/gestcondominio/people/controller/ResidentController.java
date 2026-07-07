package br.com.gestcondominio.people.controller;

import br.com.gestcondominio.people.dto.ResidentRequest;
import br.com.gestcondominio.people.dto.ResidentResponse;
import br.com.gestcondominio.people.services.ResidentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/residents")
public class ResidentController {

    private final ResidentService service;

    public ResidentController(ResidentService service) { this.service = service; }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public ResidentResponse create(@Valid @RequestBody ResidentRequest request) { return service.create(request); }

    @GetMapping("/{id}")
    public ResidentResponse findById(@PathVariable Long id) { return service.findById(id); }

    @GetMapping
    public List<ResidentResponse> findAll() { return service.findAll(); }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
}