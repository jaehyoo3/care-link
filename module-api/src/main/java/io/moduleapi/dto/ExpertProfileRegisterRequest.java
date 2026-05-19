package io.moduleapi.dto;

import io.modulecore.domain.ExpertType;
import jakarta.validation.constraints.NotNull;

public record ExpertProfileRegisterRequest(
    @NotNull ExpertType expertType,
    Double baseLatitude,
    Double baseLongitude,
    Integer hourlyRate,
    String introduction
) {}

