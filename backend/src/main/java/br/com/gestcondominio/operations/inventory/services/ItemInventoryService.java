package br.com.gestcondominio.operations.inventory.services;

import br.com.gestcondominio.core.exceptions.DomainException;
import br.com.gestcondominio.operations.inventory.dto.ItemInventoryRequest;
import br.com.gestcondominio.operations.inventory.dto.ItemInventoryResponse;
import br.com.gestcondominio.operations.inventory.entities.Inventory;
import br.com.gestcondominio.operations.inventory.entities.ItemInventory;
import br.com.gestcondominio.operations.inventory.enums.SituationItem;
import br.com.gestcondominio.operations.inventory.repository.ItemInventoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ItemInventoryService {

    private final ItemInventoryRepository repository;
    private final InventoryService inventoryService;

    public ItemInventoryService(ItemInventoryRepository repository, InventoryService inventoryService) {
        this.repository = repository;
        this.inventoryService = inventoryService;
    }

    @Transactional
    public ItemInventoryResponse create(ItemInventoryRequest request) {
        Inventory inventory = inventoryService.getById(request.inventoryId());
        ItemInventory entity = new ItemInventory();
        applyRequest(entity, request);
        entity.setInventory(inventory);
        return toResponse(repository.save(entity));
    }

    @Transactional
    public ItemInventoryResponse update(Long id, ItemInventoryRequest request) {
        ItemInventory entity = getById(id);
        Inventory inventory = inventoryService.getById(request.inventoryId());
        applyRequest(entity, request);
        entity.setInventory(inventory);
        return toResponse(repository.save(entity));
    }

    public ItemInventoryResponse findById(Long id) {
        return toResponse(getById(id));
    }

    public List<ItemInventoryResponse> findAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional
    public void delete(Long id) {
        repository.delete(getById(id));
    }

    public ItemInventory getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new DomainException("Item not found"));
    }

    public List<ItemInventoryResponse> findBySituation(String situation) {
        return repository.findBySituation(SituationItem.valueOf(situation))
                .stream().map(this::toResponse).toList();
    }

    private void applyRequest(ItemInventory entity, ItemInventoryRequest request) {
        entity.setName(request.name());
        entity.setDescription(request.description());
        entity.setQuantity(request.quantity());
        entity.setValue(request.value());
        entity.setSituation(SituationItem.valueOf(request.situation()));
    }

    private ItemInventoryResponse toResponse(ItemInventory entity) {
        return new ItemInventoryResponse(
                entity.getId(), entity.getName(), entity.getDescription(),
                entity.getQuantity(), entity.getValue(), entity.getSituation().name(),
                entity.getInventory().getId(), entity.getInventory().getName());
    }
}