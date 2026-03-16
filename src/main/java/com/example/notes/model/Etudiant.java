package com.example.notes.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "etudiant")
public class Etudiant {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(name = "name", nullable = false, length = 255)
    private String name;
    
    // Le mappedBy = "etudiant" fait référence au champ "etudiant" dans la classe Notes
    @OneToMany(mappedBy = "etudiant", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Notes> notes = new ArrayList<>();
    
    // Constructeurs
    public Etudiant() {}
    
    public Etudiant(String name) {
        this.name = name;
    }
    
    // Getters et Setters
    public Integer getId() {
        return id;
    }
    
    public void setId(Integer id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public List<Notes> getNotes() {
        return notes;
    }
    
    public void setNotes(List<Notes> notes) {
        this.notes = notes;
    }
    
    // Méthode utilitaire pour ajouter une note
    public void addNote(Notes note) {
        notes.add(note);
        note.setEtudiant(this);  // Ici on utilise setEtudiant()
    }
    
    // Méthode utilitaire pour retirer une note
    public void removeNote(Notes note) {
        notes.remove(note);
        note.setEtudiant(null);  // Ici on utilise setEtudiant()
    }
}