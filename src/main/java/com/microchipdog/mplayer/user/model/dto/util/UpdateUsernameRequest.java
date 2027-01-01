package com.microchipdog.mplayer.user.model.dto.util;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record UpdateUsernameRequest(@NotBlank @Pattern(regexp = "[a-zA-Z0-9_.-]{3,32}") String username) {
    
}
