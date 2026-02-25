package com.example.jeudemot;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.content.SharedPreferences;
//pour stocker les données
import android.content.Context;
//pour pouvoir utiliser SharedPreferences
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.EditText;
import android.widget.Toast;

public class JoueurBRegistration extends AppCompatActivity {
    private EditText editNom, editMotSecret;
    private RadioButton btnFemme, btnHomme;
    public String nomB, genreB, motSecretB, nomA, genreA, motSecretA;

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_joueur_b_registration);
        editNom = findViewById(R.id.nomJoueur);
        editMotSecret = findViewById(R.id.motSecret);
        btnFemme = findViewById(R.id.btnFemme);
        btnHomme = findViewById(R.id.btnHomme);
        Button btnEnregistrer = findViewById(R.id.btnEnregistrer);
        Button exit_btn = findViewById(R.id.exit_btn);
        Button previous_btn = findViewById(R.id.previous_btn);

        //        action sur les boutons
        exit_btn.setOnClickListener(v -> {
            finishAffinity();
            //                finishActivity(); ferme toutes les activités et sprt de l'application
        });
        previous_btn.setOnClickListener(v -> {
            Intent intent = new Intent(JoueurBRegistration.this, ChoixModeActivity.class);
            startActivity(intent);
        });
        btnEnregistrer.setOnClickListener(v -> sauvegarderEtcontinuer());
    }
    private void sauvegarderEtcontinuer(){
        nomB = editNom.getText().toString().trim();
        motSecretB = editMotSecret.getText().toString().trim();
        genreB = "";
        if (btnHomme.isChecked()){
            genreB = "homme";
        } else if (btnFemme.isChecked()) {
            genreB = "femme";
        }
        //    verification du remplissage du formulaire
        if(nomB.isEmpty() || motSecretB.isEmpty() || genreB.isEmpty()){
            Toast.makeText(this,"Veuillez remplir tous les champs",Toast.LENGTH_SHORT).show();
            return;
        }
        /*on demarre la prochaine activité*/

        //        creation de l'intent pour usage des données à la page suivante
        Intent joueurBData= new Intent();
        /*mettons les donnees dans l'intent */
        joueurBData.putExtra("nom", nomB);
        joueurBData.putExtra("genre", genreB);
        joueurBData.putExtra("motSecret", motSecretB);
        joueurBData.putExtra("joueur", "B");
        //Enregistrer que le joueur A est complet
        GameState gameState = GameState.getInstance();//création de l'instance
        gameState.setJoueurBComplete(joueurBData);//recuperation des données du joueurA
        //Vérifier si le joueurA s'est deja enregistré
        if (gameState.isJoueurAComplete()){
            //joueurA deja enregistré -> allons à la page de proposition de B
            Intent intent = new Intent(JoueurBRegistration.this, Jeu2JoueursActivity.class);
            //passage des données des 2 joueurs
            intent.putExtra("joueurBNom", nomB);
            intent.putExtra("joueurBGenre", genreB);
            intent.putExtra("joueurBMotSecret", motSecretB);
            intent.putExtra("nbreEssaisB",4);

            Intent joueurAData = gameState.getJoeurAData();
            intent.putExtra("joueurANom",joueurAData.getStringExtra("nom"));
            intent.putExtra("joueurAGenre",joueurAData.getStringExtra("genre"));
            intent.putExtra("joueurAMotSecret",joueurAData.getStringExtra("motSecret"));
            intent.putExtra("nbreEssaisB",joueurAData.getIntExtra("nbreEssaisA",4));
            intent.putExtra("dernierEnregistre","B");
            intent.addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION);//pas d'animation plus rapide
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);//evite de creer plusieurs instances
            startActivity(intent);
        }else {
            // jourA pas encore inscrit
            Intent intent1 = new Intent(JoueurBRegistration.this, JoueurARegistration.class);
            startActivity(intent1);
        }
        //   sauvegarde longue durée avec SharedPreferences
//        SharedPreferences prefs = getSharedPreferences("JeuDeMotData", Context.MODE_PRIVATE);
//        SharedPreferences.Editor editor = prefs.edit();
//        editor.putString("nom", nom);
//        editor.putString("genre", genre);
//        editor.putString("motSecret", motSecret);
//        editor.apply();/*sauvegarde dans la mémoire interne du telephone*/
    }

}
