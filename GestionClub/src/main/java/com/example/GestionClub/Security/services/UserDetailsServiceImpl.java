package com.example.GestionClub.Security.services;


import com.example.GestionClub.Model.Compte;
import com.example.GestionClub.Repositories.CompteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
    @Autowired
    private CompteRepository compteRepository;

    @Override
    public UserDetails loadUserByUsername(String login) throws UsernameNotFoundException {
        Compte compte = compteRepository.findByLogin(login)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + login));

        System.out.println("Found user: " + login + " with role: " + compte.getRole());

        UserDetails userDetails = UserDetailsImpl.build(compte);
        System.out.println("UserDetails created with authorities: " + userDetails.getAuthorities());

        return userDetails;
    }
}