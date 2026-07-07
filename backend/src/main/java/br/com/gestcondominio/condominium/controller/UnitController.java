package br.com.gestcondominio.condominium.controller;

import br.com.gestcondominio.condominium.dto.UnitRequest;
import br.com.gestcondominio.condominium.dto.UnitResponse;
import br.com.gestcondominio.condominium.services.UnitService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/units")
public class UnitController {
    private final UnitService unitService;
    public UnitController(UnitService unitService) { this.unitService = unitService; }
    @GetMapping public List<UnitResponse> findAll() { return unitService.findAll(); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public UnitResponse create(@Valid @RequestBody UnitRequest request) { return unitService.create(request); }
    @PutMapping("/{id}") public UnitResponse update(@PathVariable Long id, @Valid @RequestBody UnitRequest request) { return unitService.update(id, request); }
    @GetMapping("/{id}") public UnitResponse getById(@PathVariable Long id) { return unitService.findById(id); }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id) { unitService.delete(id); }
    @PostMapping("/validate-permillage") public void validatePermillage() { unitService.validatePermillage(); }
}
