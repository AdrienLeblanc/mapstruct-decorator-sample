package fr.celld.mapstructdecoratorsample.services;

import fr.celld.mapstructdecoratorsample.domain.Person;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class PersonService {

    public Person fetchById(UUID personId) {
        return Person.builder()
                .id(personId)
                .firstName("John")
                .lastName("Doe")
                .build();
    }

}
