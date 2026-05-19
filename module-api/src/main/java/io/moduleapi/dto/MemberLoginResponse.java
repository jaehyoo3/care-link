package io.moduleapi.dto;

public record MemberLoginResponse(
    String accessToken,
    String email
) {}

