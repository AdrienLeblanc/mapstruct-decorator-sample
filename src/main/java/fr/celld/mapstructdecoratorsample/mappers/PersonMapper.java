package fr.celld.mapstructdecoratorsample.mappers;

import fr.celld.mapstructdecoratorsample.domain.Couple;
import fr.celld.mapstructdecoratorsample.mappers.decorators.PersonMapperDecorator;
import org.mapstruct.DecoratedWith;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.UUID;

@Mapper
@DecoratedWith(PersonMapperDecorator.class)
public interface PersonMapper {

    @Mapping(target = "nbChildren", constant = "2")
    @Mapping(target = "husband", ignore = true) // decorated
    @Mapping(target = "wife", ignore = true) // decorated
    Couple toCouple(UUID idPerson1, UUID idPerson2);

}
