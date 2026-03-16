package com.example.notes.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "professeur")
public class Professeur {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(name = "name", nullable = false, length = 255)
    private String name;
    
    @OneToMany(mappedBy = "professeur", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Notes> notes = new ArrayList<>();
    
    // Constructeurs
    public Professeur() {}
    
    public Professeur(String name) {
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
}