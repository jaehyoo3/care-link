package io.moduleapi.dto;

import io.modulecore.domain.MemberRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record MemberSignupRequest(
    @Email @NotBlank String email,
    @NotBlank String password,
    @NotBlank String name,
    String phoneNumber,
    @NotNull MemberRole role
) {}

