package com.example.jeudemot;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
//pour stocker les données
import android.content.Context;
//pour pouvoir utiliser SharedPreferences
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class Mode2Joueurs extends AppCompatActivity {
    private Button btnJoueurA, btnJoueurB, exit_btn, previous_btn;
    private TextView duel;
    @SuppressLint("MissingInflatedId")
    @Override
    protected   void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_deux_joueurs);
        btnJoueurA = findViewById(R.id.btnJoueurA);
        btnJoueurB = findViewById(R.id.btnJoueurB);
        exit_btn = findViewById(R.id.exit_btn);
        previous_btn = findViewById(R.id.previous_btn);
        duel = findViewById(R.id.duelTextView);
        exit_btn.setOnClickListener(v -> {
            finishAffinity();
            //                finishActivity(); ferme toutes les activités et sprt de l'application
        });
        previous_btn.setOnClickListener(v -> {
            Intent intent = new Intent(Mode2Joueurs.this, ChoixModeActivity.class);
            startActivity(intent);
        });
        btnJoueurA.setOnClickListener(v -> {
            Intent intent = new Intent(Mode2Joueurs.this, JoueurARegistration.class);
            startActivity(intent);
        });
        btnJoueurB.setOnClickListener(v -> {
            Intent intent = new Intent(Mode2Joueurs.this, JoueurBRegistration.class);
            startActivity(intent);
        });
    }
}
