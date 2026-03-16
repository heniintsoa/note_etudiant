package com.example.notes.controller;  

import org.springframework.stereotype.Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.Map;

import com.example.notes.service.NotesService;

@Controller
public class VerificationController {

    @Autowired
    private NotesService notesService;

    @GetMapping("/form")
    public String form() {
        return "form";  // Retourne form.jsp
    }

    @PostMapping("/resultat")
    public String verifier(@RequestParam("idCandidature") int etudiantId,
                          @RequestParam("idMatiere") int matiereId,
                          Model model) {
        
        Map<String, Object> resultat = notesService.getResultatDetails(etudiantId, matiereId);
        
        model.addAttribute("idCandidature", etudiantId);
        model.addAttribute("idMatiere", matiereId);
        model.addAttribute("etudiantNom", resultat.get("etudiantNom"));
        model.addAttribute("matiereNom", resultat.get("matiereNom"));
        model.addAttribute("min", resultat.get("min"));
        model.addAttribute("max", resultat.get("max"));
        model.addAttribute("moyenne", resultat.get("moyenne"));
        model.addAttribute("moyenneDifferences", resultat.get("moyenneDifferences"));
        model.addAttribute("resolution", resultat.get("resolution"));
        model.addAttribute("noteFinale", resultat.get("noteFinale"));
        model.addAttribute("conditionRemplie", resultat.get("conditionRemplie"));
        
        return "resultat";
    }
}