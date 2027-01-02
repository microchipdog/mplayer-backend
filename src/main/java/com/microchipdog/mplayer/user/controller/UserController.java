package com.microchipdog.mplayer.user.controller;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.microchipdog.mplayer.user.model.dto.UserDto;
import com.microchipdog.mplayer.user.model.dto.util.UpdateAvatarRequest;
import com.microchipdog.mplayer.user.model.dto.util.UpdateDisplayNameRequest;
import com.microchipdog.mplayer.user.model.dto.util.UpdateUsernameRequest;
import com.microchipdog.mplayer.user.service.UserService;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/me")
    public UserDto me(@AuthenticationPrincipal Jwt jwt) {
        return userService.getCurrentUser(userId(jwt));
    }

    @PatchMapping("/me/display-name")
    public UserDto updateDisplayName(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody UpdateDisplayNameRequest request) {
        return userService.updateDisplayName(userId(jwt), request);
    }

    @PatchMapping("/me/username")
    public UserDto updateUsername(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody UpdateUsernameRequest request) {
        return userService.updateUsername(userId(jwt), request);
    }

    @PatchMapping("/me/avatar")
    public UserDto updateAvatar(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody UpdateAvatarRequest request) {
        return userService.updateAvatar(userId(jwt), request);
    }

    private int userId(Jwt jwt) {
        return Integer.parseInt(jwt.getSubject());
    }
}
