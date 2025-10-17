package it.oussama.crudspringbootunittests.repository;

import it.oussama.crudspringbootunittests.entities.Person;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
@DataJpaTest
class personRepositoryTest {
    @Autowired
    private personRepository repository;
    @Test
    void shouldGetAllPersons() {
        //Act
        List<Person> persons = repository.findAll();
        //Assert
        assertEquals(3, persons.size());
        assertEquals("Oussama", persons.get(0).getName());
    }

}