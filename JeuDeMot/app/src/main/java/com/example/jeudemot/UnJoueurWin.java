package com.example.jeudemot;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;




public class UnJoueurWin extends AppCompatActivity {
    private Button btnRejouer, exit_btn, btnMenu;
    private ImageView avatar,winnerTextImageView;
    private  TextView affichageNomJoueur, solo;
    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_un_joueur_win);
        avatar = findViewById(R.id.avatar);
        winnerTextImageView = findViewById(R.id.winnerTextImageView);
        affichageNomJoueur = findViewById(R.id.affichageNomJoueur);
        solo = findViewById(R.id.solo);
        btnRejouer = findViewById(R.id.btnRejouer);
        btnMenu = findViewById(R.id.btnMenu);
        exit_btn = findViewById(R.id.exit_btn);
        //      recuperation du nom et du genre pour l'image'
        Intent intent = getIntent();
        String nom = intent.getStringExtra("nom");
        String genre = intent.getStringExtra("genre");
        String motSecret = intent.getStringExtra("motSecret");
        //        affichage du nom du joueur
        affichageNomJoueur.setText(nom);
        /*changement de l'image en fonction du genre*/
        if (genre != null && genre.equalsIgnoreCase("homme")){
            avatar.setImageResource(R.drawable.boy_avatar_modified);
        }else {
            avatar.setImageResource(R.drawable.girl_avatar_modified);
        }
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
            Intent intentMenu = new Intent(UnJoueurWin.this,ChoixModeActivity.class);
            startActivity(intentMenu);
        });
        String finalNom = nom;
        String finalGenre = genre;
        btnRejouer.setOnClickListener(v -> {
            Intent intentRejouer = new Intent(UnJoueurWin.this,ModeUnJoueur.class);
            intentRejouer.putExtra("nom", finalNom);
            intentRejouer.putExtra("genre", finalGenre);
            intentRejouer.putExtra("motSecret", motSecret);
            startActivity(intentRejouer);
        });
    }
}
