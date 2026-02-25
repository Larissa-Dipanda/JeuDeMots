package com.example.jeudemot;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

/** @noinspection ALL*/
public class AccueilActivity extends AppCompatActivity {

   /** @noinspection FieldCanBeLocal*/
   private  Button exit_btn, startButton;
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_accueil);
        exit_btn = findViewById(R.id.exit_btn);
        startButton = findViewById(R.id.startButton);
        startButton.setOnClickListener(v -> {
            Intent intent = new Intent(AccueilActivity.this,ChoixModeActivity.class);
            startActivity(intent);
        });
        exit_btn.setOnClickListener(v -> {
            finishAffinity();
//                finishActivity(); ferme toutes les activités et sprt de l'application
        });
    }
}