package com.example.GestionClub.Model;

import jakarta.persistence.*;
import java.util.Set;

@Entity
@Table(name = "Activité")
public class Activite {
    @Id
    @Column(name = "CodeAct")
    private String codeAct;

    @Column(name = "LibAct", nullable = false)
    private String libAct;

    @OneToMany(mappedBy = "activite")
    private Set<Seance> seances;

    // Constructors, getters, and setters
    public Activite() {
    }

    public Activite(String codeAct, String libAct) {
        this.codeAct = codeAct;
        this.libAct = libAct;
    }

    // Getters and setters
    public String getCodeAct() {
        return codeAct;
    }

    public void setCodeAct(String codeAct) {
        this.codeAct = codeAct;
    }

    public String getLibAct() {
        return libAct;
    }

    public void setLibAct(String libAct) {
        this.libAct = libAct;
    }

    public Set<Seance> getSeances() {
        return seances;
    }

    public void setSeances(Set<Seance> seances) {
        this.seances = seances;
    }
}