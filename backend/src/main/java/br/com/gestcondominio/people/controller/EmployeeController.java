package br.com.gestcondominio.people.controller;

import br.com.gestcondominio.people.dto.EmployeeRequest;
import br.com.gestcondominio.people.dto.EmployeeResponse;
import br.com.gestcondominio.people.services.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) { this.service = service; }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public EmployeeResponse create(@Valid @RequestBody EmployeeRequest request) { return service.create(request); }

    @PutMapping("/{id}")
    public EmployeeResponse update(@PathVariable Long id, @Valid @RequestBody EmployeeRequest request) { return service.update(id, request); }

    @GetMapping("/{id}")
    public EmployeeResponse findById(@PathVariable Long id) { return service.findById(id); }

    @GetMapping
    public List<EmployeeResponse> findAll() { return service.findAll(); }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
}