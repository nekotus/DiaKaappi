package com.example.security;

import com.example.data.AppUser;
import com.example.data.AppUserRepository;
import com.example.data.Role;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;


// testikäyttäjät
@Component
public class DataInitializer implements CommandLineRunner {
    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;

    //Konstruktori
    public DataInitializer(
            AppUserRepository appUserRepository,
            PasswordEncoder passwordEncoder) {

        this.appUserRepository = appUserRepository;
        this.passwordEncoder = passwordEncoder;
    }

    //sovelluksen käynnistyessä
    @Override
    public void run(String... args) {

        createUser("Admin", "admin123", Role.ADMIN);

        createUser("User", "user123", Role.USER);

        createUser("Super", "super123", Role.SUPER);



    }


    // käyttäjän luominen
    private void createUser(
            String username,
            String password,
            Role role) {

        if (!appUserRepository.existsByUsername(username)) {

            AppUser appUser = new AppUser();

            appUser.setUsername(username);

            appUser.setPasswordHash(
                    passwordEncoder.encode(password)
            );

            appUser.setRole(role);

            // Tallennetaan käyttäjä tietokantaan
            appUserRepository.save(appUser);
        }
    }
    }
