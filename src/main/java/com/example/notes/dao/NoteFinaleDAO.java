package com.example.notes.dao;

public class NoteFinaleDAO {
    private double min;
    private double max;
    private double moyenne;
    private double moyenneDifferences;  
    private String resolution; // "Petit", "Grand", "Moyenne"
    private boolean conditionRemplie;   
    private double noteFinale;

    // Constructeur avec tous les champs
    public NoteFinaleDAO(double min, double max, double moyenne, 
                        double moyenneDifferences, String resolution, 
                        boolean conditionRemplie, double noteFinale) {
        this.min = min;
        this.max = max;
        this.moyenne = moyenne;
        this.moyenneDifferences = moyenneDifferences;
        this.resolution = resolution;
        this.conditionRemplie = conditionRemplie;
        this.noteFinale = noteFinale;
    }
    
    // Constructeur par défaut (optionnel)
    public NoteFinaleDAO() {}
    
    // Getters et Setters pour tous les champs
    public double getMin() {
        return min;
    }
    public void setMin(double min) {
        this.min = min;
    }
    
    public double getMax() {
        return max;
    }
    public void setMax(double max) {
        this.max = max;
    }
    
    public double getMoyenne() {
        return moyenne;
    }
    public void setMoyenne(double moyenne) {
        this.moyenne = moyenne;
    }
    
    // 👇 NOUVEAU getter et setter pour moyenneDifferences
    public double getMoyenneDifferences() {
        return moyenneDifferences;
    }
    public void setMoyenneDifferences(double moyenneDifferences) {
        this.moyenneDifferences = moyenneDifferences;
    }
    
    public String getResolution() {
        return resolution;
    }
    public void setResolution(String resolution) {
        this.resolution = resolution;
    }
    
    // 👇 NOUVEAU getter et setter pour conditionRemplie
    public boolean isConditionRemplie() {
        return conditionRemplie;
    }
    public void setConditionRemplie(boolean conditionRemplie) {
        this.conditionRemplie = conditionRemplie;
    }
    
    public double getNoteFinale() {
        return noteFinale;
    }
    public void setNoteFinale(double noteFinale) {
        this.noteFinale = noteFinale;
    }
}