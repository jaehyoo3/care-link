package io.moduleapi.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public record ReservationRequest(
    @NotNull Long expertId,
    @NotNull Long petId,
    @NotNull LocalDateTime serviceStartTime,
    @NotNull LocalDateTime serviceEndTime,
    @NotNull Integer totalAmount
) {}

