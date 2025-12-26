package br.com.GCprot.controller;

import br.com.GCprot.entities.Inventory;
import br.com.GCprot.entities.ItemInventory;
import br.com.GCprot.services.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventarios")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

  

    
    @GetMapping
    public List<Inventory> readInventoryAll() {
        return inventoryService.readInventoryAll();
    }

   
    @GetMapping("/{id}")
    public ResponseEntity<Inventory> readInventory(@PathVariable int id){
        return new ResponseEntity<>(inventoryService.readInventory(id), HttpStatus.OK);
    }

    
    @PostMapping
    public ResponseEntity<Inventory> createInventory(@RequestBody Inventory inventory) {
        return new ResponseEntity<>(inventoryService.createInventory(inventory), HttpStatus.CREATED);
    }

   
    @PutMapping("/{id}")
    public ResponseEntity<Inventory> updateInventory(@PathVariable int id, @RequestBody Inventory inventoryDetails) {
        
        Inventory inventoryToUpdate = new Inventory(
            id,
            inventoryDetails.getName(),
            inventoryDetails.getType()
        );
        return new ResponseEntity<>(inventoryService.updateInventory(inventoryToUpdate), HttpStatus.OK);
    }

    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInventory(@PathVariable int id) {
        inventoryService.deleteInventory(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

   

    
    @PostMapping("/itens")
    public ResponseEntity<ItemInventory> createItemInventory(@RequestBody ItemInventory item) {
        return new ResponseEntity<>(inventoryService.createItemInventory(item), HttpStatus.CREATED);
    }

   
    @GetMapping("/itens/all")
    public List<ItemInventory> readItemInventoryAll() {
        return inventoryService.readItemInventoryAll();
    }
    
   
    @GetMapping("/itens/{id}")
    public ResponseEntity<ItemInventory> readItemInventory(@PathVariable int id){
        return new ResponseEntity<>(inventoryService.readItemInventory(id), HttpStatus.OK);
    }

    
    @PutMapping("/itens")
    public ResponseEntity<ItemInventory> updateItemInventory(@RequestBody ItemInventory itemUpdate) {
        return new ResponseEntity<>(inventoryService.updateItemInventory(itemUpdate), HttpStatus.OK);
    }
    
    
    @DeleteMapping("/itens/{id}")
    public ResponseEntity<Void> deleteItemInventory(@PathVariable int id) {
        inventoryService.deleteItemInventory(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    
    @GetMapping("/{inventoryId}/itens")
    public List<ItemInventory> getItemsByInventoryId(@PathVariable int inventoryId) {
        return inventoryService.readItemsByInventoryId(inventoryId);
    }
}