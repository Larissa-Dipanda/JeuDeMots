package com.example.jeudemot;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

/** @noinspection ALL*/
public class ChoixModeActivity extends AppCompatActivity {
    private  Button btnUnJoueur, btnDeuxJoueurs, exit_btn, previous_btn;
    @Override
    protected  void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_choix_mode);
//        Affiche tout le layout de la page xml
//        lions les boutons
        btnUnJoueur = findViewById(R.id.btnUnJoueur);
        btnDeuxJoueurs = findViewById(R.id.btnDeuxJoueurs);
        exit_btn =findViewById(R.id.exit_btn);
        previous_btn = findViewById(R.id.previous_btn);
//        ecoute du clic des boutons
        btnUnJoueur.setOnClickListener(v -> {
            Intent intent = new Intent(ChoixModeActivity.this, ModeUnJoueur.class);
            startActivity(intent);
        });
        btnDeuxJoueurs.setOnClickListener(v -> {
            Intent intent = new Intent(ChoixModeActivity.this, Mode2Joueurs.class);
            startActivity(intent);
        });
        previous_btn.setOnClickListener(v -> {
            Intent intent = new Intent(ChoixModeActivity.this, AccueilActivity.class);
            startActivity(intent);
        });
        exit_btn.setOnClickListener(v -> finishAffinity());
    }

}
