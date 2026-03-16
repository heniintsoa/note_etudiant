package com.example.notes.repository;

import com.example.notes.model.Matiere;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface MatiereRepository extends JpaRepository<Matiere, Integer> {
    
    // Recherche par nom (exact)
    Optional<Matiere> findByName(String name);
    
    // Recherche par nom (partiel, insensible à la casse)
    List<Matiere> findByNameContainingIgnoreCase(String name);
    
    // Vérifier si une matière existe avec cet ID
    boolean existsById(Integer id);
    
    // Recherche des matières enseignées par un professeur
    @Query("SELECT DISTINCT m FROM Matiere m JOIN Notes n ON m.id = n.matiere.id WHERE n.professeur.id = :professeurId")
    List<Matiere> findMatieresByProfesseurId(@Param("professeurId") Integer professeurId);
    
    // Recherche des matières où un étudiant a des notes
    @Query("SELECT DISTINCT m FROM Matiere m JOIN Notes n ON m.id = n.matiere.id WHERE n.etudiant.id = :etudiantId")
    List<Matiere> findMatieresByEtudiantId(@Param("etudiantId") Integer etudiantId);
    
    // Obtenir une matière avec ses paramètres
    @Query("SELECT m FROM Matiere m LEFT JOIN FETCH m.parametres WHERE m.id = :id")
    Optional<Matiere> findByIdWithParametres(@Param("id") Integer id);
    
    // Compter le nombre de matières
    long count();
    
    // Obtenir toutes les matières triées par nom
    List<Matiere> findAllByOrderByNameAsc();
    
    // Obtenir toutes les matières triées par nom (ordre décroissant)
    List<Matiere> findAllByOrderByNameDesc();
    
    // Recherche des matières avec un seuil spécifique dans leurs paramètres
    @Query("SELECT m FROM Matiere m JOIN m.parametres p WHERE p.seuil = :seuil")
    List<Matiere> findMatieresBySeuil(@Param("seuil") Double seuil);
}