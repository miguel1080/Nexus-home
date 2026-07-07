package br.com.gestcondominio.people.controller;

import br.com.gestcondominio.people.dto.PersonRequest;
import br.com.gestcondominio.people.dto.PersonResponse;
import br.com.gestcondominio.people.services.PersonService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/people")
public class PersonController {

    private final PersonService service;

    public PersonController(PersonService service) { this.service = service; }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public PersonResponse create(@Valid @RequestBody PersonRequest request) { return service.create(request); }

    @PutMapping("/{id}")
    public PersonResponse update(@PathVariable Long id, @Valid @RequestBody PersonRequest request) { return service.update(id, request); }

    @GetMapping("/{id}")
    public PersonResponse findById(@PathVariable Long id) { return service.findById(id); }

    @GetMapping
    public List<PersonResponse> findAll() { return service.findAll(); }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
}