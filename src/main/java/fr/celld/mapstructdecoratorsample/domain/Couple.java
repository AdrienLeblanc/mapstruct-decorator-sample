package fr.celld.mapstructdecoratorsample.domain;

import lombok.Builder;

@Builder(toBuilder = true)
public record Couple(
        Person husband,
        Person wife,
        int nbChildren
) {
}
