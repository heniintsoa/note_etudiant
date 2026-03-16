package com.example.notes.model;

import jakarta.persistence.*;

@Entity
@Table(name = "parametre")
public class Parametre {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    // Le nom de ce champ DOIT correspondre à "matiere" dans le mappedBy
    @ManyToOne
    @JoinColumn(name = "matiere_id", nullable = false)
    private Matiere matiere;  // ⚠️ Le champ doit s'appeler "matiere" (pas "matiereId" ou autre)
    
    @ManyToOne
    @JoinColumn(name = "comparateur_id", nullable = false)
    private Comparateur comparateur;
    
    @ManyToOne
    @JoinColumn(name = "resolution_id", nullable = false)
    private Resolution resolution;
    
    @Column(name = "seuil", nullable = false)
    private Double seuil;
    
    // Constructeurs
    public Parametre() {}
    
    // Getters et Setters
    public Integer getId() {
        return id;
    }
    
    public void setId(Integer id) {
        this.id = id;
    }
    
    public Matiere getMatiere() {  // Getter pour matiere
        return matiere;
    }
    
    public void setMatiere(Matiere matiere) {  // Setter pour matiere
        this.matiere = matiere;
    }
    
    public Comparateur getComparateur() {
        return comparateur;
    }
    
    public void setComparateur(Comparateur comparateur) {
        this.comparateur = comparateur;
    }
    
    public Resolution getResolution() {
        return resolution;
    }
    
    public void setResolution(Resolution resolution) {
        this.resolution = resolution;
    }
    
    public Double getSeuil() {
        return seuil;
    }
    
    public void setSeuil(Double seuil) {
        this.seuil = seuil;
    }
}