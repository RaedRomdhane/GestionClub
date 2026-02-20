package com.example.GestionClub.Repositories;

import com.example.GestionClub.Model.Compte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CompteRepository extends JpaRepository<Compte, Long> {
    Optional<Compte> findByLogin(String login);
    Boolean existsByLogin(String login);
}