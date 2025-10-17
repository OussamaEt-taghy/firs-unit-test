package it.oussama.crudspringbootunittests.repository;

import it.oussama.crudspringbootunittests.entities.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface personRepository extends JpaRepository<Person, Long> {
}
