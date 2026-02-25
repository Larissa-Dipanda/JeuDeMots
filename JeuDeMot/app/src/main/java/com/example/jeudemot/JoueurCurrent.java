package com.example.jeudemot;

import androidx.appcompat.app.AppCompatActivity;

public class JoueurCurrent extends AppCompatActivity {
    private  static  JoueurCurrent instance;
    private  String nom;
    private String motSecret;
    private char[] motSecretTab;
    private  int essaiMax;
    private int compteur;
    private String proposition;
    private  char[] essaiVisibles;
    private boolean tourA;
    private  char[] tabVisibleJ;
    private  JoueurCurrent(){
        essaiMax = 4;
        compteur = 0;

    }
    public  static  JoueurCurrent getInstance(){
        if (instance == null){
            instance = new JoueurCurrent();
        }
        return  instance;
    }
    public  String getNom(){
        return  nom;
    }
    private  String getMotSecret(){
        return  motSecret;
    }
    public  void setNom(String nom){
        this.nom = nom;
    }
    public void setMotSecret(String motSecret){
        this.motSecret = motSecret;
        this.motSecretTab = motSecret.toCharArray();
    }
    public  int getEssaiMax(){
        return  essaiMax;
    }
    public int getCompteur(){
        return  compteur;
    }
    public int affichage(){
        essaiMax = motSecret.length();
        return  essaiMax;
    }
    public char[] comparaison(String motCache, String proposition){
        if (tourA){//ceci c'est pour recupere la la table avec le 1er indice pour chaque joueur
          JoueurAProposition obj = new JoueurAProposition();
          tabVisibleJ = obj.motCacheTabA;
        }else {
            JoueurBProposition obj = new JoueurBProposition();
            tabVisibleJ = obj.motCacheTabB;
        }
        compteur = 0;// remet le compteur à jour à chaque tour vu que c'est une variable globale
        char[] motCacheInv =tabVisibleJ;
        char [] motCacheTab = motCache.toCharArray();
        char[] propositionTab = proposition.toCharArray();
        for (int i = 0; i < motCache.length(); i++) {
            if (motCacheTab[i] == propositionTab[i]) {
                motCacheInv[i] = propositionTab[i];
                compteur++;
            }
            if ( motCacheTab[i] != propositionTab[i] && motCacheInv[i] != '_') {
                motCacheInv[i] = tabVisibleJ[i];/*si la lettre est deja visible on la garde grace a la variable tabInvisibleJ qui n'est pas modifiee*/
            }
        }
        tabVisibleJ=motCacheInv;
        return motCacheInv;
    }
    public  int comptageJ(){
        return  compteur;
    }
    public  void changeJoueur(){
        if (tourA){
            tourA = false;
        }else {
            tourA = true;
        }
    }
    public  boolean isTourA(){// getter pour le système de tours
        return  tourA;
    }
    public  void setTourA(boolean tourA){
        this.tourA = tourA;
    }
    public void initialiserTour(String dernierEnregistre){//methode pour initialiser le 1er joueur
       if (dernierEnregistre.equals("A")){
           tourA = true;// jouer A commence
       }else {
           tourA = false;
       }
    }
    public void reinitialiser(){// methode pour reinitialiser le jeu
        instance = null;
    }
    public String recupererProposition(){ // recuperation de la proposition du  joueurCurrent
        if (tourA){
             proposition = getIntent().getStringExtra("propositionA");
        }else {
            proposition = getIntent().getStringExtra("propositionB");
        }
        return proposition;
    }
}
