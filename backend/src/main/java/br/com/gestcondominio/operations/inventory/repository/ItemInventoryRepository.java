package br.com.gestcondominio.operations.inventory.repository;

import br.com.gestcondominio.operations.inventory.entities.ItemInventory;
import br.com.gestcondominio.operations.inventory.enums.SituationItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ItemInventoryRepository extends JpaRepository<ItemInventory, Long> {
    List<ItemInventory> findBySituation(SituationItem situation);
}