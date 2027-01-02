package com.microchipdog.mplayer.auth.dto;

import java.nio.charset.StandardCharsets;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CredentialsRequest(
    @NotBlank @Pattern(regexp = "[a-zA-Z0-9_.-]{3,32}") String username,
    @NotBlank @Size(min = 8, max = 72) String password
) {
    @AssertTrue(message = "BCrypt passwords cannot exceed 72 bytes")
    public boolean isPasswordWithinByteLimit() {
        return password == null || password.getBytes(StandardCharsets.UTF_8).length <= 72;
    }
}
