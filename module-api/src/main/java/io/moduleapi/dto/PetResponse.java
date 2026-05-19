package io.moduleapi.dto;

import io.modulecore.domain.Pet;

public record PetResponse(
    Long id,
    String name,
    String breed,
    Integer birthYear,
    Double weight,
    String specialNotes
) {
    public static PetResponse from(Pet pet) {
        return new PetResponse(
                pet.getId(),
                pet.getName(),
                pet.getBreed(),
                pet.getBirthYear(),
                pet.getWeight(),
                pet.getSpecialNotes()
        );
    }
}

