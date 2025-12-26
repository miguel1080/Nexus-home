package br.com.GCprot.controller;

import br.com.GCprot.entities.Unit;
import br.com.GCprot.services.UnitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/units")
public class UnitController {

    @Autowired
    private UnitService unitService;

    @PostMapping
    public ResponseEntity<Unit> createUnit(@RequestBody Unit unit) {
        return new ResponseEntity<>(unitService.createUnit(unit), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Unit>> readUnitAll() {
        return new ResponseEntity<>(unitService.readUnitAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Unit> readUnit(@PathVariable int id) {
        return new ResponseEntity<>(unitService.readUnit(id), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Unit> updateUnit(@PathVariable int id, @RequestBody Unit unit) {
        return new ResponseEntity<>(unitService.updateUnit(id, unit), HttpStatus.OK);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deleteUnit(@PathVariable int id) {
        return new ResponseEntity<>(unitService.deleteUnit(id), HttpStatus.NO_CONTENT);
    }
}