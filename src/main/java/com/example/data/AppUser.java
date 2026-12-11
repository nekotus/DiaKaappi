package com.example.data;

import com.vaadin.copilot.shaded.checkerframework.checker.units.qual.C;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.stereotype.Component;

// käyttäjäentiteetti
@Entity
@Table(name = "app_users")
public class AppUser {

    // yksilöllinen tunniste
    @Id@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //Käyttäjätunnus
    @NotBlank
    @Column(nullable = false, unique = true)
    private String username;

    // salasana
    @NotBlank
    @Column( nullable = false)
    private String passwordHash;

    //rooli
    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;



    // getteri ja setterit

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}
