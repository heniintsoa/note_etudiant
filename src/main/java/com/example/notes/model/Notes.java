package com.example.notes.model;

import jakarta.persistence.*;

@Entity
@Table(name = "notes")
public class Notes {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    // Le nom de ce champ DOIT correspondre à ce qui est dans mappedBy
    // Si mappedBy = "etudiant", alors ce champ doit s'appeler "etudiant"
    @ManyToOne
    @JoinColumn(name = "etudiant_id", nullable = false)
    private Etudiant etudiant;  // ⚠️ Le nom du champ est "etudiant" (pas "etudiantId" ou autre)
    
    @ManyToOne
    @JoinColumn(name = "matiere_id", nullable = false)
    private Matiere matiere;
    
    @ManyToOne
    @JoinColumn(name = "professeur_id", nullable = false)
    private Professeur professeur;
    
    @Column(name = "valeur", nullable = false)
    private Double valeur;
    
    // Constructeurs
    public Notes() {}
    
    // Getters et Setters
    public Integer getId() {
        return id;
    }
    
    public void setId(Integer id) {
        this.id = id;
    }
    
    public Etudiant getEtudiant() {  // Getter pour etudiant
        return etudiant;
    }
    
    public void setEtudiant(Etudiant etudiant) {  // Setter pour etudiant
        this.etudiant = etudiant;
    }
    
    public Matiere getMatiere() {
        return matiere;
    }
    
    public void setMatiere(Matiere matiere) {
        this.matiere = matiere;
    }
    
    public Professeur getProfesseur() {
        return professeur;
    }
    
    public void setProfesseur(Professeur professeur) {
        this.professeur = professeur;
    }
    
    public Double getValeur() {
        return valeur;
    }
    
    public void setValeur(Double valeur) {
        this.valeur = valeur;
    }
}