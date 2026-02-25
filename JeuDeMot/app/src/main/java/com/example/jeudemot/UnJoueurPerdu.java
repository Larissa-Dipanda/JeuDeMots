package com.example.jeudemot;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class UnJoueurPerdu extends AppCompatActivity {
    private Button btnRejouer, exit_btn, btnMenu;
    private  TextView affichageNomJoueur, solo, motRevele;
    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_un_joueur_lost);
        solo = findViewById(R.id.solo);
        motRevele = findViewById(R.id.motdevoileTextView);
        btnRejouer = findViewById(R.id.btnRejouer);
        btnMenu = findViewById(R.id.btnMenu);
        exit_btn = findViewById(R.id.exit_btn);
        affichageNomJoueur = findViewById(R.id.affichageNomJoueur);
        //      recuperation des données
        Intent intent = getIntent();
        String nom = intent.getStringExtra("nom");
        String genre = intent.getStringExtra("genre");
        String motSecret = intent.getStringExtra("motSecret");
        assert motSecret != null;
        char[] motSecretTab = motSecret.toCharArray();
        //        affichage du nom du joueur
        affichageNomJoueur.setText(nom);
        //revelation du mot
        StringBuilder phrase = new StringBuilder("le mot était: "  );
        for (char c : motSecretTab) {
            phrase.append(c);
        }
        motRevele.setText(phrase);

        //       verifier si les données existent
        Intent intent1 = getIntent();
        if (intent1 != null){
            nom = intent1.getStringExtra("nom");
            genre =intent1.getStringExtra("genre");

            // verifier que les données ne sont pas nulles
            if (nom != null && !nom.isEmpty()){
                affichageNomJoueur.setText(nom);
            }else{
                affichageNomJoueur.setText("Joueur");
            }
        }
        //        action sur les boutons
        exit_btn.setOnClickListener(v -> {
            finishAffinity();
            //  finishActivity(); ferme toutes les activités et sprt de l'application
        });
        btnMenu.setOnClickListener(v -> {
            Intent intentMenu = new Intent(UnJoueurPerdu.this,ChoixModeActivity.class);
            startActivity(intentMenu);
        });
        String finalNom = nom;/*ici je recupere le nom qui a été recupéré de la page precedente je le passe à une variable pour
        l'envoyer dans l'intent */
        String finalGenre = genre;
        btnRejouer.setOnClickListener(v -> {
            Intent intentRejouer = new Intent(UnJoueurPerdu.this,ModeUnJoueur.class);
            intentRejouer.putExtra("nom", finalNom);
            intentRejouer.putExtra("genre", finalGenre);
            intentRejouer.putExtra("motSecret", motSecret);
            startActivity(intentRejouer);
        });
    }
}
