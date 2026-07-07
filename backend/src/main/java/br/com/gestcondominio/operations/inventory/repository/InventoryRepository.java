package br.com.gestcondominio.operations.inventory.repository;

import br.com.gestcondominio.operations.inventory.entities.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {}