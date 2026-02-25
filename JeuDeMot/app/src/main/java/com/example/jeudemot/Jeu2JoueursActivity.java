package com.example.jeudemot;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class Jeu2JoueursActivity extends AppCompatActivity {
    private JoueurCurrent joueurCurrent;
    private  JoueurCurrent joueurOpposant;
    private  String motCache, proposition;
    public  String nomA, genreA, motSecretA, nomB, genreB, motSecretB;
    private int nbreEssais = 4;
    private int tableInvisible1,tableInvisible2 ;
    private char[] tabAJour ;
    private  boolean continuerJeu;
    @Override
    protected  void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        //initialiser les variables;
        continuerJeu = true;
        nbreEssais = 4;
        //recuperation de qui etait le dernier à s'enregistre et des donnees des joueurs
        String dernierEnregistre = getIntent().getStringExtra("dernierEnregistre");
        String nomA = getIntent().getStringExtra("joueurANom");
        String genreA = getIntent().getStringExtra("joueurAGenre");
        String motSecretA = getIntent().getStringExtra("joueurAMotSecret");
        String nomB = getIntent().getStringExtra("joueurBNom");
        String genreB = getIntent().getStringExtra("joueurBGenre");
        String motSecretB = getIntent().getStringExtra("joueurBMotSecret");
        //initialiser le jeu
        JoueurCurrent jeu = JoueurCurrent.getInstance();
        assert dernierEnregistre != null;
        jeu.initialiserTour(dernierEnregistre);
        //lancer la logique du jeu
        demrrerJeu();
    }
    private  void demrrerJeu(){
        if (continuerJeu){
            boolean tourActuel = JoueurCurrent.getInstance().isTourA();
            GameState game = GameState.getInstance();
            if (tourActuel){
                //motCache prend la valeur du motSecret du joueur B
                motCache = game.getJoeurBData().getStringExtra("motSecret");
                //redirection vers la page de proposition du joueur A
                Intent intent = new Intent(Jeu2JoueursActivity.this, JoueurAProposition.class);
                startActivity(intent);
            }else{
                motCache = game.getJoeurAData().getStringExtra("motSecret");
                //redirection vers la page de proposition de B
                Intent intent = new Intent(Jeu2JoueursActivity.this, JoueurBProposition.class);
                startActivity(intent);
            }
            //configurer le joueur actuel
            joueurCurrent.setMotSecret(motCache);//on attribue au joueurCurrent le mot à deviner
            proposition = joueurCurrent.recupererProposition();
            tabAJour = joueurCurrent.comparaison(motCache,proposition);
        }
    }
}
