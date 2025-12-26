package br.com.GCprot.repository;
import br.com.GCprot.entities.ItemInventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;



@Repository
public interface ItemInventoryRepository extends JpaRepository<ItemInventory, Integer> {


    List<ItemInventory> findByInventoryId(int inventoryId);
}
