package com.example.jeudemot;

import android.content.Intent;

public class GameState {
    /*cette classe permet de gerer les données du mode à 2 joueurs et de tester si les 2 joueurs ont renseigné leurs informations pour passer à la page de
    proposition de l'autre joueur une fois*/
    private static  GameState instance;
    private  boolean joueurAComplete = false;
    private  boolean joueurBComplete = false;
    private Intent joeurAData;
    private Intent joeurBData;
    private  int nbreEssaisA = 4, nbreEssaisB = 4;
    private  GameState(){}// constructeur privé pour empecher la création directe d'instances
    public  static  GameState getInstance(){
        //Creation d'une methode statique qui retourne l'instance unique de GameState
        if (instance == null){
            instance = new GameState();
        }
        return  instance;
    }
    //Méthodes pour gérer les états
    public  void setJoueurAComplete(Intent data){
        // methode pour marquer le JoueurA comme ayant fini son inscription:stocke les donnees dans jourADate et met JouerAComplete true
        this.joeurAData = data;
        this.joueurAComplete = true;
    }
    public  void setJoueurBComplete(Intent data){
        this.joeurBData = data;
        this.joueurBComplete = true;
    }
    public boolean isJoueurAComplete(){return  joueurAComplete;}
    public boolean isJoueurBComplete(){return  joueurBComplete;}
    public Intent getJoeurAData(){return joeurAData;}
    public Intent getJoeurBData(){return joeurBData;}
    public int getNbreEssaisA(){return  nbreEssaisA;}
    public  int getNbreEssaisB() {return  nbreEssaisB;}

}
