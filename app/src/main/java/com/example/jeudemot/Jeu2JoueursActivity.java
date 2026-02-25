package com.example.jeudemot;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class Jeu2JoueursActivity extends AppCompatActivity {
    private Joueur joueurCurrent;
    private Joueur joueurOpposant;
    private  String motCache, proposition;
    public  String nomA, genreA, motSecretA, nomB, genreB, motSecretB, nom , genre;
    private int nbreEssais = 4;
    private int tableInvisible1,tableInvisible2 ;
    private boolean result = false ;//il s'agit du resultat de la comparaison entre la proposition du joueur et le motSecret de son opposant
    private  boolean tourA, tourActuel;
    private ActivityResultLauncher<Intent> propositionLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK){
                    Intent data = result.getData();
                    if (data != null){
                        String propostion = data.getStringExtra("proposition");
                        //traiter la proposition
                    }
                }
            }
    );
    @Override
    protected  void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        GameState game = GameState.getInstance();
        Joueur jeu = Joueur.getInstance();
        String dernierEnregistre = getIntent().getStringExtra("dernierEnregistre");
        assert dernierEnregistre != null;
        jeu.initialiserTour(dernierEnregistre);
        //lancer la logique du jeu
        if (dernierEnregistre.equals("A")) {
            Intent intent = new Intent(Jeu2JoueursActivity.this, JoueurAProposition.class);
            propositionLauncher.launch(intent);
            motCache = game.getJoeurBData().getStringExtra("motSecret");
        } else {
            Intent intent = new Intent(Jeu2JoueursActivity.this, JoueurBProposition.class);
            propositionLauncher.launch(intent);
            motCache = game.getJoeurAData().getStringExtra("motSecret");
        }
//        assert motCache != null;
//        result = jeu.comparaison(motCache, proposition);
//        Intent intent = new Intent(Jeu2JoueursActivity.this, ChoixModeActivity.class);
//        startActivity(intent);
    }
}
