package ru.netology.netologyhibernate.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.netology.netologyhibernate.entity.Person;
import ru.netology.netologyhibernate.entity.PersonId;

import java.util.List;
import java.util.Optional;

public interface PersonRepository extends JpaRepository<Person, PersonId> {
    List<Person> findByCityOfLiving(String city);

    List<Person> findByAgeLessThanOrderByAgeAsc(int age);

    Optional<Person> findByNameAndSurname(String name, String surname);
}
