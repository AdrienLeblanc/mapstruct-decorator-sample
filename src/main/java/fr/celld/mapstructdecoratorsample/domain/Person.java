package fr.celld.mapstructdecoratorsample.domain;

import lombok.Builder;

import java.util.UUID;

@Builder
public record Person(
        UUID id,
        String firstName,
        String lastName
) {
}
