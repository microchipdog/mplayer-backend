package com.microchipdog.mplayer.auth.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.microchipdog.mplayer.auth.dto.AuthResponse;
import com.microchipdog.mplayer.auth.dto.CredentialsRequest;
import com.microchipdog.mplayer.user.model.User;
import com.microchipdog.mplayer.user.repo.UserRepo;

@Service
public class AuthService {

    @Autowired
    private UserRepo repo;

    @Autowired
    private PasswordEncoder encoder;

    @Autowired
    private JwtService jwtService;

    private final String dummyHash = encoder.encode("missing-user");

    public AuthResponse register(CredentialsRequest request) {
        String username = request.username();
        if (repo.existsByUsername(username)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username already taken");
        }

        User user = new User(username, encoder.encode(request.password()));
        try {
            repo.saveAndFlush(user);
        } catch (DataIntegrityViolationException ex) {
            if (repo.existsByUsername(username)) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Username already taken");
            }
            throw ex;
        }
        return jwtService.issueToken(user.getId());
    }

    public AuthResponse login(CredentialsRequest request) {
        User user = repo.findByUsername(request.username()).orElse(null);
        String hash = user == null ? dummyHash : user.getPasswordHash();
        if (!encoder.matches(request.password(), hash) || user == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid username or password");
        }
        return jwtService.issueToken(user.getId());
    }

}
