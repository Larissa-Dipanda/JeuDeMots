package com.example.jeudemot;

import android.content.Intent;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.result.ActivityResultCaller;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class Joueur extends AppCompatActivity {
    private  static Joueur instance;
    private  String nom, genre;
    private String motSecret;
    private char[] motCacheTabBackup;
    public char[] motCacheTab;
    private  int essaiMax;
    private boolean motInitialise = false;
    private int compteur;
    private String proposition;
    private  char[] tabVisibleJ;
    private boolean tourA;
    boolean result = false;
   public int nbreEssais = 4;
    private Joueur(){
        essaiMax = 4;
        compteur = 0;

    }
    public  static Joueur getInstance(){
        if (instance == null){
            instance = new Joueur();
        }
        return  instance;
    }
    public  String getNom(){
        return  nom;
    }
    public  String getGenre(){return genre;}
    private  String getMotSecret(){
        return  motSecret;
    }
    public  void setNom(String nom){
        this.nom = nom;
    }
    public  void setGenre(String genre){
        this.genre = genre;
    }
    public void setMotSecret(String motSecret){
        this.motSecret = motSecret;
    }
    public void setNbreEssais(int nbreEssais){this.nbreEssais = nbreEssais;}
    public  int getNbreEssais(){
        return  nbreEssais;
    }
//    public  int getEssaiMax(){
//        return  essaiMax;
//    }
//    public int getCompteur(){
//        return  compteur;
//    }
//    public int affichage(){
//        essaiMax = motSecret.length();
//        return  essaiMax;
//    }
    public boolean comparaison(String motSecret, String proposition){
        motCacheTabBackup = motCacheTab.clone();
        compteur = 0;
        //deboggage des valeurs
        Log.d("DEBUG", "=== DEBUT COMPARAISON ===");
        Log.d("DEBUG", "Mot secret: '" + motSecret + "'(longueur: " +motSecret.length() +")");
        Log.d("DEBUG", "Proposition: '" + proposition + "'(longueur: " +proposition.length() +")");
        //nettoyer les chaines
        String motSecretClean = motSecret.trim().toLowerCase();
        String propositionClean = proposition.trim().toLowerCase();
        Log.d("DEBUG", "Mot secret nettoyé: '"+ motSecretClean + "'");
        Log.d("DEBUG", "Proposition nettoyé: '"+ propositionClean + "'");
        if (motSecretClean.equalsIgnoreCase(propositionClean)){
            Log.d("DEBUG", "VICTOIRE DIRECTE !");
            result = true;
        }
        if (motSecret.length() != proposition.length()){
            Log.d("DEBUG", "Longueurs différentes - échec");
            motCacheTab = motCacheTabBackup;//pour conserver motCacheTab si la taille de la proposition n'est pas corecte
            motInitialise = true;
            Toast.makeText(this,"La taille votre proposition n'est pas correcte",Toast.LENGTH_SHORT).show();
            return result = false;
        }
        char[] motSecretTab = motSecretClean.toCharArray();
        char[] propositionTab = propositionClean.toCharArray();
        Log.d("DEBUG", "Etat actuel de motCacheTab: " + new String(motCacheTab));
        /*Mise à jour progressive: revelation des lettres correctement placées*/
        for (int i = 0; i<motSecret.length(); i++){
            if (motSecretTab[i] == propositionTab[i]){
                Log.d("DEBUG", "Lettre "+ i + " correcte: "+ motSecretTab[i]);
                /*seulement si la lettre est bonne*/
                motCacheTab[i] = motSecretTab[i];
                compteur++;
            }else {
                Log.d("DEBUG", "Lettre "+ i + " incorrecte:ettendue = "+ motSecretTab[i]);
                //            ne rien faire si les lettres ne correspondent pas
            }
        }
        Log.d("DEBUG", "Nouveau motCacheTab: " + new String(motCacheTab));
        //        verifier si le mot est complet
        boolean motComplet = true;
        for (int i = 0; i<motCacheTab.length; i++){
            if (motCacheTab[i] == '_'){
                motComplet = false;
                Log.d("DEBUG", "Position "+ i + " encore cachée");
            }
        }
        Log.d("DEBUG", "Mot complet: " + motComplet);
        Log.d("DEBUG", "=== FIN COMPARAISON ===");
        tabVisibleJ=motCacheTab;
        return motComplet;
    }
    public  int comptageJ(){
        return  compteur;
    }
    public  boolean changeJoueur(){
        if (tourA){
            tourA = false;
        }else {
            tourA = true;
        }
        return tourA;
    }
    public  boolean isTourA(){// getter pour le système de tours
        return  tourA;
    }
    public  void setTourA(boolean tourA){
        this.tourA = tourA;
    }
    public void initialiserTour(String dernierEnregistre){//methode pour initialiser le 1er joueur
       if (dernierEnregistre.equals("A")){
           JoueurAProposition obj = new JoueurAProposition();
           motCacheTab = obj.motCacheTabA;
           motInitialise = obj.motInitialiseA;
           tourA = true;// jouer A commence
       }else {
           JoueurBProposition obj = new JoueurBProposition();
           motCacheTab = obj.motCacheTabB;
           motInitialise = obj.motInitialiseB;
           tourA = false;
       }
    }
    public void reinitialiser(){// methode pour reinitialiser le jeu
        instance = null;
    }
//    public String recupererProposition(){ // recuperation de la proposition du  joueurCurrent
//        if (tourA){
//             proposition = getIntent().getStringExtra("propositionA");
//        }else {
//            proposition = getIntent().getStringExtra("propositionB");
//        }
//        return proposition;
//    }

    public boolean isMotInitialise() {
        return motInitialise;
    }

    public void setMotInitialise(boolean motInitialise) {
        this.motInitialise = motInitialise;
    }
}
