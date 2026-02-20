package com.example.GestionClub.Services;


import com.example.GestionClub.Model.Activite;
import com.example.GestionClub.Repositories.ActiviteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ActiviteService {
    private final ActiviteRepository activiteRepository;

    @Autowired
    public ActiviteService(ActiviteRepository activiteRepository) {
        this.activiteRepository = activiteRepository;
    }

    public List<Activite> getAllActivites() {
        return activiteRepository.findAll();
    }

    public Optional<Activite> getActiviteById(String codeAct) {
        return activiteRepository.findById(codeAct);
    }

    public Activite createActivite(Activite activite) {
        return activiteRepository.save(activite);
    }

    public Activite updateActivite(String codeAct, Activite activiteDetails) {
        Activite activite = activiteRepository.findById(codeAct)
                .orElseThrow(() -> new RuntimeException("Activité not found with code: " + codeAct));

        activite.setLibAct(activiteDetails.getLibAct());
        return activiteRepository.save(activite);
    }

    public void deleteActivite(String codeAct) {
        activiteRepository.deleteById(codeAct);
    }
}