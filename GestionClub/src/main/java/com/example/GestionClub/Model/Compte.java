package com.example.GestionClub.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "compte",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = "login")
        })
public class Compte {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 20)
    @Column(unique = true)
    private String login;

    @NotBlank
    @Size(max = 120)
    @Column(length = 60) // BCrypt hashes are 60 chars long
    private String password;

    @Enumerated(EnumType.STRING)
    private ERole role;

    // Constructeurs, getters et setters
    public Compte() {
    }

    public Compte(String login, String password, ERole role) {
        this.login = login;
        this.password = password;
        this.role = role;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getLogin() {
        return login;
    }
    public void setLogin(String login) {
        this.login = login;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public ERole getRole() {
        return role;
    }
    public void setRole(ERole role) {
        this.role = role;
    }
}