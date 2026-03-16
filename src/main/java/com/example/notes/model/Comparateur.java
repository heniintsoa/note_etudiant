package com.example.notes.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "comparateur")
public class Comparateur {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(name = "ref", nullable = false, length = 2)
    private String ref;  // '<', '>', '<=', '>='
    
    @OneToMany(mappedBy = "comparateur")
    private List<Parametre> parametres = new ArrayList<>();
    
    // Constructeurs
    public Comparateur() {}
    
    public Comparateur(String ref) {
        this.ref = ref;
    }
    
    // Getters et Setters
    public Integer getId() {
        return id;
    }
    
    public void setId(Integer id) {
        this.id = id;
    }
    
    public String getRef() {
        return ref;
    }
    
    public void setRef(String ref) {
        this.ref = ref;
    }
    
    public List<Parametre> getParametres() {
        return parametres;
    }
    
    public void setParametres(List<Parametre> parametres) {
        this.parametres = parametres;
    }
}