package com.example.notes.dao;

public class VerificationForm {
    private int idCandidature;
    private int idMatiere;

    // Constructeur par défaut
    public VerificationForm() {}

    // Getters et Setters
    public int getIdCandidature() {
        return idCandidature;
    }

    public void setIdCandidature(int idCandidature) {
        this.idCandidature = idCandidature;
    }

    public int getIdMatiere() {
        return idMatiere;
    }
    
    public void setIdMatiere(int idMatiere) {
        this.idMatiere = idMatiere;
    }
}