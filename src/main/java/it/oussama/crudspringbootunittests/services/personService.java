package it.oussama.crudspringbootunittests.services;

import it.oussama.crudspringbootunittests.entities.Person;
import it.oussama.crudspringbootunittests.repository.personRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class personService {
    private personRepository repository;

    public Person findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public List<Person> findAll() {
        return repository.findAll();
    }
    public Person save(Person person) {
        return repository.save(person);
    }
    public void delete(Person person) {
        repository.delete(person);
    }
}
