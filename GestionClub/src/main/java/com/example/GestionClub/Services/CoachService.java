package com.example.GestionClub.Services;


import com.example.GestionClub.Model.Coach;
import com.example.GestionClub.Repositories.CoachRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CoachService {
    private final CoachRepository coachRepository;

    @Autowired
    public CoachService(CoachRepository coachRepository) {
        this.coachRepository = coachRepository;
    }

    public List<Coach> getAllCoaches() {
        return coachRepository.findAll();
    }

    public Optional<Coach> getCoachById(String codeCo) {
        return coachRepository.findById(codeCo);
    }

    public Coach createCoach(Coach coach) {
        return coachRepository.save(coach);
    }

    public Coach updateCoach(String codeCo, Coach coachDetails) {
        Coach coach = coachRepository.findById(codeCo)
                .orElseThrow(() -> new RuntimeException("Coach not found with code: " + codeCo));

        coach.setNom(coachDetails.getNom());
        coach.setPrenom(coachDetails.getPrenom());
        return coachRepository.save(coach);
    }

    public void deleteCoach(String codeCo) {
        coachRepository.deleteById(codeCo);
    }
}