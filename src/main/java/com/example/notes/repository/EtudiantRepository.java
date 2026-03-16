package com.example.notes.repository;

import com.example.notes.model.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface EtudiantRepository extends JpaRepository<Etudiant, Integer> {
    
    // Recherche par nom (exact)
    Optional<Etudiant> findByName(String name);
    
    // Recherche par nom (partiel, insensible à la casse)
    List<Etudiant> findByNameContainingIgnoreCase(String name);
    
    // Vérifier si un étudiant existe avec cet ID
    boolean existsById(Integer id);
    
    // Recherche des étudiants qui ont des notes dans une matière spécifique
    @Query("SELECT DISTINCT e FROM Etudiant e JOIN Notes n ON e.id = n.etudiant.id WHERE n.matiere.id = :matiereId")
    List<Etudiant> findEtudiantsByMatiereId(@Param("matiereId") Integer matiereId);
    
    // Compter le nombre d'étudiants
    long count();
    
    // Recherche des étudiants avec leurs notes (chargement eager)
    @Query("SELECT e FROM Etudiant e LEFT JOIN FETCH e.notes WHERE e.id = :id")
    Optional<Etudiant> findByIdWithNotes(@Param("id") Integer id);
    
    // Obtenir tous les étudiants triés par nom
    List<Etudiant> findAllByOrderByNameAsc();
    
    // Obtenir tous les étudiants triés par nom (ordre décroissant)
    List<Etudiant> findAllByOrderByNameDesc();
}