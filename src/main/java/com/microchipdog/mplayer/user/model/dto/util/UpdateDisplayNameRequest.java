package com.microchipdog.mplayer.user.model.dto.util;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateDisplayNameRequest(@NotBlank @Size(max = 64) String displayName) {

}
