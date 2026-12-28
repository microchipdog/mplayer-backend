package com.microchipdog.mplayer.user.model.dto;

import com.microchipdog.mplayer.user.model.User;

public record UserDto(
    int id,
    String username
) {
    public UserDto(User user) {
        this(user.getId(), user.getUsername());
    }
}
