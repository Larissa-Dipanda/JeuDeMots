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

public class JoueurARegistration extends AppCompatActivity {
    private EditText editNom, editMotSecret;
    private RadioButton btnFemme, btnHomme;
    public  String nomA, genreA, motSecretA;
    public  int nbreEssais = 4;

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_joueur_a_registation);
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
            Intent intent = new Intent(JoueurARegistration.this, ChoixModeActivity.class);
            startActivity(intent);
        });
        btnEnregistrer.setOnClickListener(v -> sauvegarderEtcontinuer());
    }
    private void sauvegarderEtcontinuer(){
         nomA = editNom.getText().toString().trim();
         motSecretA = editMotSecret.getText().toString().trim();
         genreA = "";
        if (btnHomme.isChecked()){
            genreA = "homme";
        } else if (btnFemme.isChecked()) {
            genreA = "femme";
        }
        //    verification du remplissage du formulaire
        if(nomA.isEmpty() || motSecretA.isEmpty() || genreA.isEmpty()){
            Toast.makeText(this,"Veuillez remplir tous les champs",Toast.LENGTH_SHORT).show();
            return;
        }
        /*on demarre la prochaine activité*/

        //        creation de l'intent pour usage des données à la page suivante
        Intent joueurAData= new Intent();
        /*mettons les donnees dans l'intent */
        joueurAData.putExtra("nom", nomA);
        joueurAData.putExtra("genre", genreA);
        joueurAData.putExtra("motSecret", motSecretA);
        joueurAData.putExtra("joueur", "A");
        //Enregistrer que le joueur A est complet
        GameState gameState = GameState.getInstance();//création de l'instance
        gameState.setJoueurAComplete(joueurAData);//recuperation des données du joueurA
        //Vérifier si le joueurB s'est deja enregistré
        if (gameState.isJoueurBComplete()){
            //joueurB deja enregistré -> allons à la page de proposition de A
            Intent intent = new Intent(JoueurARegistration.this, Jeu2JoueursActivity.class);
            //passage des données des 2 joueurs
            intent.putExtra("joueurANom", nomA);
            intent.putExtra("joueurAGenre", genreA);
            intent.putExtra("joueurAMotSecret", motSecretA);
            intent.putExtra("nbreEssaisA",4);

            Intent joueurBData = gameState.getJoeurBData();
            intent.putExtra("joueurBNom",joueurBData.getStringExtra("nom"));
            intent.putExtra("joueurBGenre",joueurBData.getStringExtra("genre"));
            intent.putExtra("joueurBMotSecret",joueurBData.getStringExtra("motSecret"));
            intent.putExtra("nbreEssaisB",joueurBData.getIntExtra("nbreEssaisB",4));
            intent.putExtra("dernierEnregistre","A");
            intent.addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION);//pas d'animation plus rapide
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);//evite de creer plusieurs instances
            startActivity(intent);
        }else {
            // jourB pas encore inscrit
            Intent intent1 = new Intent(JoueurARegistration.this, JoueurBRegistration.class);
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
