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

public class ModeUnJoueur extends AppCompatActivity {
    private EditText editNom, editMotSecret;
    private RadioButton btnFemme, btnHomme;

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_un_joueur);
        editNom = findViewById(R.id.nomJoueur);
        editMotSecret = findViewById(R.id.motSecret);
        btnFemme = findViewById(R.id.btnFemme);
        btnHomme = findViewById(R.id.btnHomme);
        Button btnJouer = findViewById(R.id.btnJouer);
        Button exit_btn = findViewById(R.id.exit_btn);
        Button previous_btn = findViewById(R.id.previous_btn);

            //        action sur les boutons
        exit_btn.setOnClickListener(v -> {
            finishAffinity();
            //                finishActivity(); ferme toutes les activités et sprt de l'application
        });
        previous_btn.setOnClickListener(v -> {
            Intent intent = new Intent(ModeUnJoueur.this, ChoixModeActivity.class);
            startActivity(intent);
        });
        btnJouer.setOnClickListener(v -> sauvegarderEtcontinuer());
    }
    private void sauvegarderEtcontinuer(){
        String nom = editNom.getText().toString().trim();
        String motSecret = editMotSecret.getText().toString().trim();
        String genre = "";
        if (btnHomme.isChecked()){
            genre = "homme";
        } else if (btnFemme.isChecked()) {
            genre = "femme";
        }
        //    verification du remplissage du formulaire
        if(nom.isEmpty() || motSecret.isEmpty() || genre.isEmpty()){
            Toast.makeText(this,"Veuillez remplir tous les champs",Toast.LENGTH_SHORT).show();
            return;
        }
            /*on demarre la prochaine activité*/

        //        creation de l'intent pour usage des données à la page suivante
        Intent intent= new Intent(ModeUnJoueur.this,UnJoueurProposition.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION);//pas d'animation plus rapide
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);//evite de creer plusieurs instances
        /*mettons les donnees dans l'intent */
        intent.putExtra("nom", nom);
        intent.putExtra("genre", genre);
        intent.putExtra("motSecret", motSecret);
        startActivity(intent);
        //   sauvegarde longue durée avec SharedPreferences
//        SharedPreferences prefs = getSharedPreferences("JeuDeMotData", Context.MODE_PRIVATE);
//        SharedPreferences.Editor editor = prefs.edit();
//        editor.putString("nom", nom);
//        editor.putString("genre", genre);
//        editor.putString("motSecret", motSecret);
//        editor.apply();/*sauvegarde dans la mémoire interne du telephone*/
    }

}
