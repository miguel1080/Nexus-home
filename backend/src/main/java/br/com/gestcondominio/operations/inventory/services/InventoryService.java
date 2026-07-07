package br.com.gestcondominio.operations.inventory.services;

import br.com.gestcondominio.core.exceptions.DomainException;
import br.com.gestcondominio.operations.inventory.dto.InventoryRequest;
import br.com.gestcondominio.operations.inventory.dto.InventoryResponse;
import br.com.gestcondominio.operations.inventory.entities.Inventory;
import br.com.gestcondominio.operations.inventory.enums.InventoryType;
import br.com.gestcondominio.operations.inventory.repository.InventoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class InventoryService {

    private final InventoryRepository repository;

    public InventoryService(InventoryRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public InventoryResponse create(InventoryRequest request) {
        Inventory entity = new Inventory();
        entity.setName(request.name());
        entity.setType(InventoryType.valueOf(request.type()));
        return toResponse(repository.save(entity));
    }

    @Transactional
    public InventoryResponse update(Long id, InventoryRequest request) {
        Inventory entity = getById(id);
        entity.setName(request.name());
        entity.setType(InventoryType.valueOf(request.type()));
        return toResponse(repository.save(entity));
    }

    public InventoryResponse findById(Long id) {
        return toResponse(getById(id));
    }

    public List<InventoryResponse> findAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional
    public void delete(Long id) {
        repository.delete(getById(id));
    }

    public Inventory getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new DomainException("Inventory not found"));
    }

    private InventoryResponse toResponse(Inventory entity) {
        return new InventoryResponse(entity.getId(), entity.getName(), entity.getType().name());
    }
}