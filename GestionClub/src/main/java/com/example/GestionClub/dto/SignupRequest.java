package com.example.GestionClub.dto;

import com.example.GestionClub.Model.ERole;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class SignupRequest {
    @NotBlank
    @Size(min = 3, max = 20)
    private String login;

    @NotBlank
    @Size(min = 6, max = 40)
    private String password;

    private ERole role;

    public String getLogin() {
        return login;
    }
    public String getPassword() {
        return password;
    }
    public void setLogin(String login) {
        this.login = login;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public ERole getRole() {
        return role;
    }
    // filepath: c:\Users\LENOVO\Downloads\GestionClub\GestionClub\src\main\java\com\example\GestionClub\dto\SignupRequest.java
    public void setRole(String role) {
        if (role != null) {
            try {
                this.role = ERole.valueOf(role);
                System.out.println("Role set to: " + this.role); // Temporary debug
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid role: " + role + ". Setting to ROLE_USER"); // Temporary debug
                this.role = ERole.ROLE_USER;
            }
        } else {
            this.role = ERole.ROLE_USER;
        }
    }
}