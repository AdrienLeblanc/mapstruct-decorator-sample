package fr.celld.mapstructdecoratorsample.mappers.decorators;

import fr.celld.mapstructdecoratorsample.domain.Person;
import fr.celld.mapstructdecoratorsample.mappers.PersonMapper;
import fr.celld.mapstructdecoratorsample.mappers.PersonMapperImpl;
import fr.celld.mapstructdecoratorsample.mappers.PersonMapperImpl_;
import fr.celld.mapstructdecoratorsample.services.PersonService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoSettings;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@MockitoSettings
class PersonMapperDecoratorTest {

    @Spy
    private PersonMapper delegate = new PersonMapperImpl_();

    @Mock
    private PersonService personService;

    @InjectMocks
    private PersonMapperImpl personMapperDecorator;

    @Test
    void should_form_couple() {
        // GIVEN
        when(personService.fetchById(any()))
                .thenAnswer(a -> Person.builder().id(a.getArgument(0)).firstName("John").lastName("Doe").build())
                .thenAnswer(a -> Person.builder().id(a.getArgument(0)).firstName("Jane").lastName("Doe").build());

        // WHEN
        final var couple = personMapperDecorator.toCouple(UUID.randomUUID(), UUID.randomUUID());

        // THEN
        verify(personService, times(2)).fetchById(any());
        assertThat(couple.nbChildren()).isEqualTo(2);
        assertThat(couple.husband()).isNotNull();
        assertThat(couple.husband().firstName()).isEqualTo("John");
        assertThat(couple.husband().lastName()).isEqualTo("Doe");
        assertThat(couple.wife()).isNotNull();
        assertThat(couple.wife().firstName()).isEqualTo("Jane");
        assertThat(couple.wife().lastName()).isEqualTo("Doe");
    }
}