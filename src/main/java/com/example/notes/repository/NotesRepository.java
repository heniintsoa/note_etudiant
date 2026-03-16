package com.example.notes.repository;

import com.example.notes.model.Notes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface NotesRepository extends JpaRepository<Notes, Integer> {

    List<Notes> findByEtudiantIdAndMatiereId(int etudiantId, int matiereId);

}
