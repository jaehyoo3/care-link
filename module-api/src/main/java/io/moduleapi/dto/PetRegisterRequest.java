package io.moduleapi.dto;

import jakarta.validation.constraints.NotBlank;

public record PetRegisterRequest(
    @NotBlank String name,
    String breed,
    Integer birthYear,
    Double weight,
    String specialNotes
) {}

