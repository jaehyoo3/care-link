package io.moduleapi.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ReviewCreateRequest(
    @NotNull Long reservationId,
    @Min(1) @Max(5) Integer score,
    @NotBlank String comment
) {}

