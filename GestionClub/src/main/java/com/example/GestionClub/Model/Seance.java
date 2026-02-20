package com.example.GestionClub.Model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "Séance")
public class Seance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "CodeAct", nullable = false)
    private Activite activite;

    @ManyToOne
    @JoinColumn(name = "CodeCo", nullable = false)
    private Coach coach;

    @Column(name = "DateSe", nullable = false)
    private LocalDate dateSe;

    @Column(name = "HeureDeb", nullable = false)
    private LocalTime heureDeb;

    @Column(name = "HeureFin", nullable = false)
    private LocalTime heureFin;

    // Constructors, getters, and setters
    public Seance() {
    }

    public Seance(Activite activite, Coach coach, LocalDate dateSe, LocalTime heureDeb, LocalTime heureFin) {
        this.activite = activite;
        this.coach = coach;
        this.dateSe = dateSe;
        this.heureDeb = heureDeb;
        this.heureFin = heureFin;
    }

    // Getters and setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Activite getActivite() {
        return activite;
    }

    public void setActivite(Activite activite) {
        this.activite = activite;
    }

    public Coach getCoach() {
        return coach;
    }

    public void setCoach(Coach coach) {
        this.coach = coach;
    }

    public LocalDate getDateSe() {
        return dateSe;
    }

    public void setDateSe(LocalDate dateSe) {
        this.dateSe = dateSe;
    }

    public LocalTime getHeureDeb() {
        return heureDeb;
    }

    public void setHeureDeb(LocalTime heureDeb) {
        this.heureDeb = heureDeb;
    }

    public LocalTime getHeureFin() {
        return heureFin;
    }

    public void setHeureFin(LocalTime heureFin) {
        this.heureFin = heureFin;
    }
}