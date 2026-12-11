package com.example.data;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

// käsittely tietokannassa
public interface AppUserRepository extends JpaRepository<AppUser, Long> {

    Optional<AppUser> findByUsername(String username);
    boolean existsByUsername(String username);
}
