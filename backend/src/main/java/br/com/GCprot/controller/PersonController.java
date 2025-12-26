// Em br.com.GCprot.controller.PersonController.java
package br.com.GCprot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import br.com.GCprot.services.PersonService;
import br.com.GCprot.entities.Person;

import java.util.List;

@RestController
@RequestMapping("/api/people")
public class PersonController {
    @Autowired 
    private PersonService personService;

    @PostMapping 
    public ResponseEntity<Person> createPerson(@RequestBody Person person) {
        return new ResponseEntity<>(personService.createPerson(person), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Person>> readPersonAll() {
        return new ResponseEntity<>(personService.readPersonAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Person> readPerson(@PathVariable int id) {
        return new ResponseEntity<>(personService.readPerson(id), HttpStatus.OK);
    }

    @PutMapping
    public ResponseEntity<Person> updatePerson(@RequestBody Person person) {
        return new ResponseEntity<>(personService.updatePerson(person), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deletePerson(@PathVariable int id) {
        return new ResponseEntity<>(personService.deletePerson(id), HttpStatus.NO_CONTENT);
    }
}