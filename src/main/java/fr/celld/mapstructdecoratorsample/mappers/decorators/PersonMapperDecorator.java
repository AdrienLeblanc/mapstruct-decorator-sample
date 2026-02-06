package fr.celld.mapstructdecoratorsample.mappers.decorators;

import fr.celld.mapstructdecoratorsample.domain.Couple;
import fr.celld.mapstructdecoratorsample.mappers.PersonMapper;
import fr.celld.mapstructdecoratorsample.services.PersonService;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.UUID;

public abstract class PersonMapperDecorator implements PersonMapper {

    @Autowired
    private PersonMapper delegate;

    @Autowired
    private PersonService personService;

    @Override
    public Couple toCouple(UUID idPerson1, UUID idPerson2) {
        final var couple = delegate.toCouple(idPerson1, idPerson2);

        return couple.toBuilder()
                .husband(personService.fetchById(idPerson1))
                .wife(personService.fetchById(idPerson2))
                .build();
    }
}
