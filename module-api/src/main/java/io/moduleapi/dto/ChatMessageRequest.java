package io.moduleapi.dto;

import io.modulecore.domain.MessageType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ChatMessageRequest(
    @NotNull Long chatRoomId,
    @NotNull MessageType messageType,
    @NotBlank String content
) {}

