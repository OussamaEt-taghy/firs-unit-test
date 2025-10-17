package it.oussama.crudspringbootunittests.controller;

import it.oussama.crudspringbootunittests.entities.Person;
import it.oussama.crudspringbootunittests.services.personService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Objects;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/persons")
public class personController {
    private final personService service;
    @GetMapping
    public ResponseEntity<List<Person>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @PostMapping
    public ResponseEntity<Person> create(@RequestBody Person person) {
      Person saved = service.save(person);
      return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<Person> update(@PathVariable Long id, @RequestBody Person person) {
        Person Existingperson = service.findById(id);
        if (Objects.nonNull(Existingperson)) {
            Existingperson.setCity(person.getCity());
            Existingperson.setName(person.getName());
            Existingperson.setPhoneNumber(person.getPhoneNumber());
            return ResponseEntity.ok(service.save(person));
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        Person person = service.findById(id);
        if (Objects.nonNull(person)) {
            service.delete(person);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
