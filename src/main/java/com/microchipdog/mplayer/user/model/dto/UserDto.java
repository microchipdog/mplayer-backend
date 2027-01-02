package com.microchipdog.mplayer.user.model.dto;

import com.microchipdog.mplayer.user.model.User;

public record UserDto(
    int id,
    String username,
    String displayName,
    String avatarUrl
) {
    public UserDto(User user) {
        this(user.getId(), user.getUsername(), user.getDisplayName(), user.getPfpUrl());
    }
}
