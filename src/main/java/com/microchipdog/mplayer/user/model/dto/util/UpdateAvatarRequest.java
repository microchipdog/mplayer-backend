package com.microchipdog.mplayer.user.model.dto.util;

import jakarta.validation.constraints.Size;

public record UpdateAvatarRequest(@Size(max = 512) String avatarUrl) {
    
}
