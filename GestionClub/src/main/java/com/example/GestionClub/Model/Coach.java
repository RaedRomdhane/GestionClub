package com.example.GestionClub.Model;

import jakarta.persistence.*;
import java.util.Set;

@Entity
@Table(name = "Coach")
public class Coach {
    @Id
    @Column(name = "CodeCo")
    private String codeCo;

    @Column(name = "Nom", nullable = false)
    private String nom;

    @Column(name = "Prénom", nullable = false)
    private String prenom;

    @OneToMany(mappedBy = "coach")
    private Set<Seance> seances;

    // Constructors, getters, and setters
    public Coach() {
    }

    public Coach(String codeCo, String nom, String prenom) {
        this.codeCo = codeCo;
        this.nom = nom;
        this.prenom = prenom;
    }

    // Getters and setters
    public String getCodeCo() {
        return codeCo;
    }

    public void setCodeCo(String codeCo) {
        this.codeCo = codeCo;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public Set<Seance> getSeances() {
        return seances;
    }

    public void setSeances(Set<Seance> seances) {
        this.seances = seances;
    }
}