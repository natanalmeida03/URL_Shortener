package dev.natangts.urlshortener.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "users")
@Getter
@Setter
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    private String username;
    private String email;
    private String password;

    private LocalDateTime lastLogin;
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(unique = true)
    private String apiKey;
    private LocalDateTime ExpireApikey;
}
