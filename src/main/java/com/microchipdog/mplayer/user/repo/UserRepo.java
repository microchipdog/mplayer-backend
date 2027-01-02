package com.microchipdog.mplayer.user.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.microchipdog.mplayer.user.model.User;

public interface UserRepo extends JpaRepository<User, Integer>{

    Optional<User> findByUsername(String username);

    boolean existsByUsername(String username);
	
}
