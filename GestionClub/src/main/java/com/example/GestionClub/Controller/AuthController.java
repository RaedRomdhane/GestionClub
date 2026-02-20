package com.example.GestionClub.Controller;

import com.example.GestionClub.Model.Compte;
import com.example.GestionClub.Model.ERole;
import com.example.GestionClub.Repositories.CompteRepository;
import com.example.GestionClub.Security.jwt.JwtUtils;
import com.example.GestionClub.Security.services.UserDetailsImpl;
import com.example.GestionClub.dto.JwtResponse;
import com.example.GestionClub.dto.LoginRequest;
import com.example.GestionClub.dto.MessageResponse;
import com.example.GestionClub.dto.SignupRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    CompteRepository compteRepository;

    @Autowired
    PasswordEncoder encoder;

    @Autowired
    JwtUtils jwtUtils;

    @PostMapping("/signin")
    public ResponseEntity<?> authenticateUser(@Valid @RequestBody LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getLogin(), loginRequest.getPassword()));

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = jwtUtils.generateJwtToken(authentication);

        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        return ResponseEntity.ok(new JwtResponse(jwt,
                userDetails.getId(),
                userDetails.getUsername(),
                userDetails.getRole()));
    }

    // filepath: c:\Users\LENOVO\Downloads\GestionClub\GestionClub\src\main\java\com\example\GestionClub\Controller\AuthController.java
    @PostMapping("/signup")
    public ResponseEntity<?> registerUser(@Valid @RequestBody SignupRequest signUpRequest) {
        System.out.println("Received signup request for: " + signUpRequest.getLogin()
                + " with role: " + (signUpRequest.getRole() != null ? signUpRequest.getRole().name() : "null"));

        if (compteRepository.existsByLogin(signUpRequest.getLogin())) {
            return ResponseEntity
                    .badRequest()
                    .body(new MessageResponse("Error: Username is already taken!"));
        }

        // Create new user's account
        Compte compte = new Compte(
                signUpRequest.getLogin(),
                encoder.encode(signUpRequest.getPassword()),
                signUpRequest.getRole() != null ? signUpRequest.getRole() : ERole.ROLE_USER
        );

        System.out.println("Creating account with role: " + compte.getRole());
        compteRepository.save(compte);

        return ResponseEntity.ok(new MessageResponse("User registered successfully!"));
    }
}