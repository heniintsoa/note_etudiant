package com.example.notes.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

import com.example.notes.repository.NotesRepository;     
import com.example.notes.repository.ParametreRepository; 
import com.example.notes.repository.EtudiantRepository;
import com.example.notes.repository.MatiereRepository;
import com.example.notes.model.Notes;                    
import com.example.notes.model.Parametre;                
import com.example.notes.model.Etudiant;
import com.example.notes.model.Matiere;
import com.example.notes.dao.NoteFinaleDAO;

@Service
public class NotesService {

    @Autowired
    private NotesRepository notesRepository;

    @Autowired
    private ParametreRepository parametreRepository;
    
    @Autowired
    private EtudiantRepository etudiantRepository;
    
    @Autowired
    private MatiereRepository matiereRepository;

    public NoteFinaleDAO calculerNoteFinale(int etudiantId, int matiereId) {
        // 1. Récupérer les notes
        List<Notes> notes = notesRepository.findByEtudiantIdAndMatiereId(etudiantId, matiereId);
        
        if (notes.isEmpty()) {
            return null;
        }
        
        // 2. Calculer min, max, moyenne des notes
        double min = notes.stream().mapToDouble(Notes::getValeur).min().getAsDouble();
        double max = notes.stream().mapToDouble(Notes::getValeur).max().getAsDouble();
        double moyenne = notes.stream().mapToDouble(Notes::getValeur).average().getAsDouble();
        
        // 3. Calculer la moyenne des différences entre toutes les paires
        double sommeDifferences = 0;
        int nombrePaires = 0;
        
        for (int i = 0; i < notes.size(); i++) {
            for (int j = i + 1; j < notes.size(); j++) {
                sommeDifferences += Math.abs(notes.get(i).getValeur() - notes.get(j).getValeur());
                nombrePaires++;
            }
        }
        
        double moyenneDifferences = (nombrePaires > 0) ? sommeDifferences / nombrePaires : 0;
        
        // 4. Récupérer TOUS les paramètres pour cette matière (MAINTENANT C'EST UNE LISTE)
        List<Parametre> parametres = parametreRepository.findByMatiereId(matiereId);
        
        if (parametres.isEmpty()) {
            return null; // Pas de paramètres configurés
        }
        
        // 5. Pour chaque paramètre, vérifier la condition
        String resolutionFinale = "Moyenne";
        boolean conditionRemplieGlobale = false;
        
        for (Parametre param : parametres) {
            boolean conditionRemplie = false;
            String comparateur = param.getComparateur().getRef();
            double seuil = param.getSeuil();
            
            switch (comparateur) {
                case "<": conditionRemplie = moyenneDifferences < seuil; break;
                case ">": conditionRemplie = moyenneDifferences > seuil; break;
                case "<=": conditionRemplie = moyenneDifferences <= seuil; break;
                case ">=": conditionRemplie = moyenneDifferences >= seuil; break;
            }
            
            if (conditionRemplie) {
                conditionRemplieGlobale = true;
                resolutionFinale = param.getResolution().getRef();
                break; // Prendre le premier paramètre qui match
            }
        }
        
        // 6. Déterminer la note finale selon la résolution
        double noteFinale;
        switch (resolutionFinale) {
            case "Petit": 
                noteFinale = min; 
                break;
            case "Grand": 
                noteFinale = max; 
                break;
            case "Moyenne": 
            default: 
                noteFinale = moyenne; 
                break;
        }
        
        // 7. Retourner les infos
        return new NoteFinaleDAO(min, max, moyenne, moyenneDifferences, 
                        resolutionFinale, conditionRemplieGlobale, noteFinale);
    }
    
    public Map<String, Object> getResultatDetails(int etudiantId, int matiereId) {
        NoteFinaleDAO dao = calculerNoteFinale(etudiantId, matiereId);
        
        Map<String, Object> result = new HashMap<>();
        
        if (dao != null) {
            result.put("min", String.format("%.2f", dao.getMin()));
            result.put("max", String.format("%.2f", dao.getMax()));
            result.put("moyenne", String.format("%.2f", dao.getMoyenne()));
            result.put("moyenneDifferences", String.format("%.2f", dao.getMoyenneDifferences()));
            result.put("resolution", dao.getResolution());
            result.put("noteFinale", String.format("%.2f", dao.getNoteFinale()));
            result.put("conditionRemplie", dao.isConditionRemplie());
            result.put("etudiantNom", getEtudiantNom(etudiantId));
            result.put("matiereNom", getMatiereNom(matiereId));
        } else {
            result.put("min", "N/A");
            result.put("max", "N/A");
            result.put("moyenne", "N/A");
            result.put("moyenneDifferences", "N/A");
            result.put("resolution", "N/A");
            result.put("noteFinale", "N/A");
            result.put("conditionRemplie", false);
            result.put("etudiantNom", getEtudiantNom(etudiantId));
            result.put("matiereNom", getMatiereNom(matiereId));
        }
        
        return result;
    }
    
    private String getEtudiantNom(int etudiantId) {
        try {
            return etudiantRepository.findById(etudiantId)
                    .map(Etudiant::getName)
                    .orElse("Étudiant inconnu (ID: " + etudiantId + ")");
        } catch (Exception e) {
            return "Étudiant inconnu (ID: " + etudiantId + ")";
        }
    }
    
    private String getMatiereNom(int matiereId) {
        try {
            return matiereRepository.findById(matiereId)
                    .map(Matiere::getName)
                    .orElse("Matière inconnue (ID: " + matiereId + ")");
        } catch (Exception e) {
            return "Matière inconnue (ID: " + matiereId + ")";
        }
    }
    
    public boolean verifier(int etudiantId, int matiereId) {
        List<Notes> notes = notesRepository.findByEtudiantIdAndMatiereId(etudiantId, matiereId);
        
        double sommeDifference = 0;
        
        for (int i = 0; i < notes.size(); i++) {
            for (int j = i + 1; j < notes.size(); j++) {
                sommeDifference += Math.abs(notes.get(i).getValeur() - notes.get(j).getValeur());
            }
        }
        
        List<Parametre> parametres = parametreRepository.findByMatiereId(matiereId);
        if (parametres.isEmpty()) return false;
        
        Parametre param = parametres.get(0); // Prendre le premier pour cette méthode existante
        
        if (param.getComparateur().getRef().equals("<")) {
            return sommeDifference < param.getSeuil();
        } else {
            return sommeDifference > param.getSeuil();
        }
    }
}