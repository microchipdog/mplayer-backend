package com.microchipdog.mplayer.user.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.microchipdog.mplayer.user.model.User;
import com.microchipdog.mplayer.user.model.dto.UserDto;
import com.microchipdog.mplayer.user.model.dto.util.UpdateAvatarRequest;
import com.microchipdog.mplayer.user.model.dto.util.UpdateDisplayNameRequest;
import com.microchipdog.mplayer.user.model.dto.util.UpdateUsernameRequest;
import com.microchipdog.mplayer.user.repo.UserRepo;

@Service
public class UserService {

    @Autowired
    private UserRepo repo;

    public UserDto getCurrentUser(int userId) {
        return new UserDto(getUser(userId));
    }

    @Transactional
    public UserDto updateDisplayName(int userId, UpdateDisplayNameRequest request) {
        User user = getUser(userId);
        user.setDisplayName(request.displayName().trim());
        return new UserDto(repo.save(user));
    }

    @Transactional
    public UserDto updateUsername(int userId, UpdateUsernameRequest request) {
        User user = getUser(userId);
        String username = request.username();
        if (!username.equals(user.getUsername()) && repo.existsByUsername(username)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username already taken");
        }
        user.setUsername(username);
        try {
            return new UserDto(repo.saveAndFlush(user));
        } catch (DataIntegrityViolationException ex) {
            if (repo.existsByUsername(username)) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Username already taken");
            }
            throw ex;
        }
    }

    @Transactional
    public UserDto updateAvatar(int userId, UpdateAvatarRequest request) {
        User user = getUser(userId);
        String avatarUrl = request.avatarUrl();
        user.setPfpUrl(avatarUrl == null || avatarUrl.isBlank() ? null : avatarUrl.trim());
        return new UserDto(repo.save(user));
    }

    private User getUser(int userId) {
        return repo.findById(userId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED));
    }
}
