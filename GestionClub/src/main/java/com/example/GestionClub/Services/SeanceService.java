package com.example.GestionClub.Services;


import com.example.GestionClub.Model.Seance;
import com.example.GestionClub.Repositories.SeanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SeanceService {
    private final SeanceRepository seanceRepository;

    @Autowired
    public SeanceService(SeanceRepository seanceRepository) {
        this.seanceRepository = seanceRepository;
    }

    public List<Seance> getAllSeances() {
        return seanceRepository.findAll();
    }

    public Optional<Seance> getSeanceById(Long id) {
        return seanceRepository.findById(id);
    }

    public Seance createSeance(Seance seance) {
        return seanceRepository.save(seance);
    }

    public Seance updateSeance(Long id, Seance seanceDetails) {
        Seance seance = seanceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Séance not found with id: " + id));

        seance.setActivite(seanceDetails.getActivite());
        seance.setCoach(seanceDetails.getCoach());
        seance.setDateSe(seanceDetails.getDateSe());
        seance.setHeureDeb(seanceDetails.getHeureDeb());
        seance.setHeureFin(seanceDetails.getHeureFin());
        return seanceRepository.save(seance);
    }

    public void deleteSeance(Long id) {
        seanceRepository.deleteById(id);
    }
}