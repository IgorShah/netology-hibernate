package ru.netology.netologyhibernate.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import ru.netology.netologyhibernate.entity.Person;

import java.util.List;

@Repository
public class PersonRepository {
    @PersistenceContext
    private EntityManager entityManager;

    public List<Person> getPersonsByCity(String city) {
        return entityManager.createQuery(
                        "select p from Person p where upper(p.cityOfLiving) = upper(:city)",
                        Person.class
                )
                .setParameter("city", city)
                .getResultList();
    }
}
