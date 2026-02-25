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

public class JoueurBNewEssai extends AppCompatActivity {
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
                        //traiter la propostion
                    }
                }
            }
    );
    @Override
    protected  void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        //initialiser les variables;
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
        Joueur jeu = Joueur.getInstance();
        assert dernierEnregistre != null;
        jeu.initialiserTour(dernierEnregistre);
        //lancer la logique du jeu
        demarrerJeu();
    }
    private  void demarrerJeu(){
        GameState game = GameState.getInstance();
        tourActuel = Joueur.getInstance().isTourA();
        //si le joueur A a été le dernierà s#enregistrer tpurA sera true et on pourra y accéder à partir de JoueurCurrent
        if (nbreEssais > 0) {
            if (tourActuel) {
                tourA = true;
                Intent joueurAData = game.getJoeurAData();
                Intent joueurBData = game.getJoeurBData();
                joueurCurrent.setNom(joueurAData.getStringExtra("nom"));
                joueurCurrent.setGenre(joueurAData.getStringExtra("genre"));
                joueurOpposant.setNom(joueurBData.getStringExtra("nom"));
                nbreEssais = joueurAData.getIntExtra("nbreEssais",4);
                nom = nomA;
                genre = genreA;
                //motCache prend la valeur du motSecret du joueur B si c'est le tour du joueur A
                motCache = game.getJoeurBData().getStringExtra("motSecret");//redirection vers la page de proposition du joueur A
//                Intent intent = new Intent(Jeu2JoueursActivity.this, JoueurAProposition.class);
//                propositionLauncher.launch(intent);
            } else {
                tourA= false;
                Intent joueurBData = game.getJoeurBData();
                Intent joueurAData = game.getJoeurAData();
                joueurCurrent.setNom(joueurBData.getStringExtra("nom"));
                joueurCurrent.setGenre(joueurBData.getStringExtra("genre"));
                joueurOpposant.setNom(joueurAData.getStringExtra("nom"));
                nbreEssais = joueurBData.getIntExtra("nbreEssais",4);
                nom = nomB;
                genre = genreB;
                motCache = game.getJoeurAData().getStringExtra("motSecret");
                //redirection vers la page de proposition de B
//                Intent intent = new Intent(Jeu2JoueursActivity.this, JoueurBProposition.class);
//                propositionLauncher.launch(intent);
            }
            nbreEssais = joueurCurrent.nbreEssais;
            //configurer le joueur actuel
            joueurCurrent.setMotSecret(motCache);//on attribue au joueurCurrent le mot à deviner
        }
    }
    private  void traiterProposition(String proposition){
        //recupere la proposition du joueur
//        joueurCurrent.recupererProposition();
        tableInvisible1 = joueurCurrent.comptageJ();
        //comparaison
        result = joueurCurrent.comparaison(motCache, proposition);
        tableInvisible2 = joueurCurrent.comptageJ();
        if (result) {
//            Intent intent = new Intent(Jeu2JoueursActivity.this, UnJoueurWin.class);
//            intent.putExtra("nom", nom);
//            intent.putExtra("genre", genre);
//            intent.putExtra("motSecret", motCache);
//            startActivity(intent);
//            finish();
//            return;
        }
        //tentative incorecte
        nbreEssais--;
        Log.d("DEBUG", "Pas de victoire - traitement de l'échec " );
        if (!result && motCache.length() != proposition.length()){
            Log.d("DEBUG", "Longueurs différentes - échec");
            Toast.makeText(this,"La taille votre proposition n'est pas correcte",Toast.LENGTH_SHORT).show();
            tourActuel  = joueurCurrent.changeJoueur();
        }
        if (!result && nbreEssais > 0 && tableInvisible1 != tableInvisible2){
//            if (tourA){
//                Intent intent = new Intent(Jeu2JoueursActivity.this, JoueurAProposition.class);
//                propositionLauncher.launch(intent);
//            }else{
//                Intent intent = new Intent(Jeu2JoueursActivity.this, JoueurBProposition.class);
//                propositionLauncher.launch(intent);
//            }
        }
        if (!result && nbreEssais > 0 && tableInvisible1  == tableInvisible2){
            tourActuel  = joueurCurrent.changeJoueur();
        }
//        if (!result && nbreEssais == 0) {
//            Log.d("DEBUG", "DEFAITE - Lancement de UnJoueurPerdu ");
//            //        creation de l'intent pour usage des données à la page suivante
//            Intent intent= new Intent(Jeu2JoueursActivity.this,UnJoueurWin.class);
//            intent.addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION);//pas d'animation plus rapide
//            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);//evite de creer plusieurs instances
//            /*mettons les donnees dans l'intent */
//            intent.putExtra("nom", joueurCurrent.getNom());
//            intent.putExtra("genre", joueurCurrent.getGenre());
//            intent.putExtra("motSecret",motCache);
//            startActivity(intent);
//            //   sauvegarde longue durée avec SharedPreferences
//            SharedPreferences prefs = getSharedPreferences("JeuDeMotData", Context.MODE_PRIVATE);
//            SharedPreferences.Editor editor = prefs.edit();
//            editor.putString("nom", nom);
//            editor.putString("genre", genre);
//            editor.putString("motSecret", motCache);
//            editor.apply();/*sauvegarde dans la mémoire interne du telephone*/
//            finish();
//        }
    }
}
