package br.com.GCprot.controller;

import br.com.GCprot.entities.Title;
import br.com.GCprot.services.TitleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/titles")

public class TitleController {
    @Autowired
    private TitleService titleService;

    @PostMapping
    public ResponseEntity<Title> createTitle(@RequestBody Title title) {
        return new ResponseEntity<>(titleService.createTitle(title), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Title>> readTitleAll() {
        return new ResponseEntity<>(titleService.readTitleAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Title> readTitle(@PathVariable int id) {
        return new ResponseEntity<>(titleService.readTitle(id), HttpStatus.OK);
    }


    
    @PutMapping("/{id}")
    public ResponseEntity<Title> updateTitle(@PathVariable int id, @RequestBody Title titleDetails) {
        
        Title titleToUpdate = new Title(
            id, 
            titleDetails.getValue(), 
            titleDetails.getVality(), 
            titleDetails.getDescription(), 
            titleDetails.getSituation(), 
            titleDetails.getType()
        );

        return new ResponseEntity<>(titleService.updateTitle(titleToUpdate), HttpStatus.OK);
    }

  
    @DeleteMapping("/{id}") 
    public ResponseEntity<Boolean> deleteTitle(@PathVariable int id) {
        return new ResponseEntity<>(titleService.deleteTitle(id),HttpStatus.NO_CONTENT);
    }
}
