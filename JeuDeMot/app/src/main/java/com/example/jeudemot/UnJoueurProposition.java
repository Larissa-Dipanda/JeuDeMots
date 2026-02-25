package com.example.jeudemot;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import java.util.Arrays;
import java.util.Random;

public class UnJoueurProposition extends AppCompatActivity {
    protected char [] motCacheTab;
    /*motCacheTab ici est le tableau qui sera mis à jour au fur et à mesure*/
    protected boolean result = true;
    private boolean motInitialise = false;// sera utiliser pour que la methode LettreVisible ne se realise pas 2 fois
    protected int nbreLettres = 0;
    protected  String motSecret1;
    protected int nbrEssais = 4, nbreLettresAttendues;
    /*avec motSecret1 je vais recuperer le motSecret pour en faire une variable globale*/
    protected String proposition;
    protected  String nom;
    protected  String genre;
    private Button btnSoumettre, exit_btn, previous_btn;
    private EditText editProposition;
    private ImageView avatar;
    private  TextView nomJoueur, indiceMot, compteurLettres;
    private  char[] motCacheTabBackup;


   @SuppressLint("SetTextI18n")
   @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_un_joueur_proposition);
        //  initialisation du PackageContext()
//       UnJoueurProposition packageContext = this;
        //   initialisation des vues
        editProposition = findViewById(R.id.propositionJoueur);
        compteurLettres = findViewById(R.id.compteurDeLettres);
        indiceMot = findViewById(R.id.indiceMot);
        nomJoueur = findViewById(R.id.nomJoueur);
        btnSoumettre = findViewById(R.id.btnSoumettre);
        exit_btn = findViewById(R.id.exit_btn);
        previous_btn = findViewById(R.id.previous_btn);
        avatar = findViewById(R.id.avatar);
        /*Recuperation des donnees enregistrees*/
        Intent intent = getIntent();
        nom = intent.getStringExtra("nom");
        genre =intent.getStringExtra("genre");
        motSecret1 = intent.getStringExtra("motSecret");
        if (motSecret1 != null){//initialisation de la variable nbreLettresAttendues
            nbreLettresAttendues = motSecret1.length();
        }else{
            nbreLettresAttendues = 7;//valeur par defaut
        }
        nomJoueur.setText(nom);
        compteurLettres.setText("0/" + nbreLettresAttendues);//histoire d'initialiser le compteur pour la vue
        setupCompteurAvecCouleurs();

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
           motSecret1 = intent1.getStringExtra("motSecret");

            //           verifier que les données ne sont pas nulles
           if (nom != null && !nom.isEmpty()){
               nomJoueur.setText(nom);
           }else{
               nomJoueur.setText("Joueur");
           }
//           stocker motSecret pour utilisation ultérieur
           this.motSecret1 = motSecret1;
       }
       /*construction du guide de mot au joueur*/
       if (!motInitialise){
             nbreLettres = motSecret1.length();
             motCacheTab = new char[nbreLettres];
             for (int i = 0; i < nbreLettres; i++){
                 motCacheTab[i] = '_';
             }
           if (nbrEssais == 4) {
               motCacheTab = lettreVisible(motSecret1);
               /*construction de la phrase à afficher*/
               StringBuilder phrase = new StringBuilder("le mot a " + nbreLettres + " lettres : ");
               for (char c : motCacheTab) {
                   phrase.append(c).append(" ");
               }
               indiceMot.setText(phrase.toString());
               motInitialise = true;
           }
       }
       //        action sur les boutons
       exit_btn.setOnClickListener(v -> {
           finishAffinity();
           //                finishActivity(); ferme toutes les activités et sprt de l'application
       });
       previous_btn.setOnClickListener(v -> {
           Intent intent2 = new Intent(UnJoueurProposition.this, ModeUnJoueur.class);
           startActivity(intent2);
       });
       btnSoumettre.setOnClickListener(v ->sauvegarderEtcontinuer());
    }

    private  void sauvegarderEtcontinuer(){
        /*recuperation de la proposition puis test*/
       proposition = editProposition.getText().toString().trim().toLowerCase();
        //configuration du compteur de lettres avec changement de couleurs
        setupCompteurAvecCouleurs();
       Log.d("DEBUG", "=== DEBUT SAUVEGARDE ====");
       Log.d("DEBUG", "Proposition saisie '" +proposition +"'");
       Log.d("DEBUG", "Mot secret: '" + motSecret1 + "'");
       Log.d("DEBUG", "Essais restants avant: " + nbrEssais);
       if (proposition.isEmpty()){
           Toast.makeText(this,"Veuillez entrer votre proposition",Toast.LENGTH_SHORT).show();
           return;
       }
        while (nbrEssais>0) {
            /*construction de la phrase à afficher*/
            StringBuilder phrase = new StringBuilder("le mot a " + nbreLettres + " lettres : ");
            for (char c : motCacheTab) {
                phrase.append(c).append(" ");
            }
            indiceMot.setText(phrase.toString());
            /* test de la proposition*/
            result = comparaison(motSecret1, proposition);
            Log.d("DEBUG", "Resultat de la comparaison: " + result);
            Intent intent;
            if (result){
                Log.d("DEBUG", "VICTOIRE DETECTEE - Lancement de UnJoueurWin ");
                intent = new Intent(UnJoueurProposition.this, UnJoueurWin.class);
                /*je peux remplacer UnJoueurProposistion.this par this si j'ai défini le packageContext*/
                intent.putExtra("nom", nom);
                intent.putExtra("genre", genre);
                intent.putExtra("motSecret", motSecret1);
                startActivity(intent);
                finish();
                return;
            }
            //tentative incorectte
            nbrEssais--;
            Log.d("DEBUG", "Pas de victoire - traitement de l'échec " );
            if (!result && motSecret1.length() != proposition.length()){
                Log.d("DEBUG", "Longueurs différentes - échec");
                Toast.makeText(this,"La taille votre proposition n'est pas correcte",Toast.LENGTH_SHORT).show();
            }
            if (!result && nbrEssais>0) {
                Log.d("DEBUG", "Essais restants après: " + nbrEssais);
                char[] motCacheTab1 = motCacheTab;
                Toast.makeText(this,"Mauvaise réponse, il vous reste "+nbrEssais+" essais",Toast.LENGTH_SHORT).show();
                editProposition.setText("");
                StringBuilder phrase1 = new StringBuilder("le mot a " + nbreLettres + " lettres : ");
                for (char c : motCacheTab1) {
                    phrase1.append(c).append(" ");
                }
                indiceMot.setText(phrase1.toString());
                return;
            }
        }
        if (!result && nbrEssais == 0) {
            Log.d("DEBUG", "DEFAITE - Lancement de UnJoueurPerdu ");
            //        creation de l'intent pour usage des données à la page suivante
            Intent intent= new Intent(UnJoueurProposition.this,UnJoueurPerdu.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION);//pas d'animation plus rapide
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);//evite de creer plusieurs instances
            /*mettons les donnees dans l'intent */
            intent.putExtra("nom", nom);
            intent.putExtra("genre", genre);
            intent.putExtra("motSecret", motSecret1);
            startActivity(intent);
            //   sauvegarde longue durée avec SharedPreferences
            SharedPreferences prefs = getSharedPreferences("JeuDeMotData", Context.MODE_PRIVATE);
            SharedPreferences.Editor editor = prefs.edit();
            editor.putString("nom", nom);
            editor.putString("genre", genre);
            editor.putString("motSecret", motSecret1);
            editor.apply();/*sauvegarde dans la mémoire interne du telephone*/
            finish();
        }
        Log.d("DEBUG", "=== FIN SAUVAGE === ");
        SharedPreferences prefs = getSharedPreferences("JeuDeMotData",Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString("result", String.valueOf(result));
        editor.apply();
    }
    private char[] lettreVisible(String motSecret){
        char[] motSecretTab = motSecret.toCharArray();
        int indexAleatoire = new Random().nextInt(nbreLettres);
        for (int i = 0; i<nbreLettres; i++){
            motCacheTab[i] = (i == indexAleatoire)? motSecretTab[i]: '_';
        }
        return motCacheTab;
    }
    private boolean comparaison(String motSecret, String proposition){
       motCacheTabBackup = motCacheTab.clone();
       //deboggage des valeurs
        Log.d("DEBUG", "=== DEBUT COMPARAISON ===");
        Log.d("DEBUG", "Mot secret: '" + motSecret + "'(longueur: " +motSecret.length() +")");
        Log.d("DEBUG", "Proposition: '" + proposition + "'(longueur: " +proposition.length() +")");
        //nettoyer les chaines
        String motSecretClean = motSecret.trim().toLowerCase();
        String propositionClean = proposition.trim().toLowerCase();
        Log.d("DEBUG", "Mot secret nettoyé: '"+ motSecretClean + "'");
        Log.d("DEBUG", "Proposition nettoyé: '"+ propositionClean + "'");
        if (motSecretClean.equalsIgnoreCase(propositionClean)){
            Log.d("DEBUG", "VICTOIRE DIRECTE !");
            result = true;
        }
        if (motSecret.length() != proposition.length()){
            Log.d("DEBUG", "Longueurs différentes - échec");
            motCacheTab = motCacheTabBackup;//pour conserver MOtCacheTab si la taille de la proposition n'est pas corecte
            motInitialise = true;
            Toast.makeText(this,"La taille votre proposition n'est pas correcte",Toast.LENGTH_SHORT).show();
            return result = false;
        }
        char[] motSecretTab = motSecretClean.toCharArray();
        char[] propositionTab = propositionClean.toCharArray();
        Log.d("DEBUG", "Etat actuel de motCacheTab: " + new String(motCacheTab));
        /*Mise à jour progressive: revelation des lettres correctement placées*/
        for (int i = 0; i<nbreLettres; i++){
            if (motSecretTab[i] == propositionTab[i]){
                Log.d("DEBUG", "Lettre "+ i + " correcte: "+ motSecretTab[i]);
                /*seulement si la lettre est bonne*/
                motCacheTab[i] = motSecretTab[i];
            }else {
                Log.d("DEBUG", "Lettre "+ i + " incorrecte:ettendue = "+ motSecretTab[i]);
                //            ne rien faire si les lettres ne correspondent pas
            }
        }
        Log.d("DEBUG", "Nouveau motCacheTab: " + new String(motCacheTab));
                //        verifier si le mot est complet
        boolean motComplet = true;
        for (int i = 0; i<motCacheTab.length; i++){
            if (motCacheTab[i] == '_'){
                motComplet = false;
                Log.d("DEBUG", "Position "+ i + " encore cachée");
            }
        }
        Log.d("DEBUG", "Mot complet: " + motComplet);
        Log.d("DEBUG", "=== FIN COMPARAISON ===");
       return motComplet;
   }
   @SuppressLint("SetTextI18n")
   private void setupCompteurAvecCouleurs(){
       editProposition.addTextChangedListener(new TextWatcher() {//ici j'ecoute si le joueur saisit pour agir
           @SuppressLint("SetTextI18n")
           @Override
           public void afterTextChanged(Editable s) {
               String textActuel = s.toString();
               int nbreLettres = textActuel.length();
               //mise à jour du compteur
               compteurLettres.setText(nbreLettres + "/" + nbreLettresAttendues);
               //changement de couleurs selon le nombre des lettres
               int couleur = obtenirCouleurSelon(nbreLettres);
               compteurLettres.setTextColor(couleur);
               //animation pour attirer l'attention
               animerCompteur();
           }

           @Override
           public void beforeTextChanged(CharSequence s, int start, int count, int after) {
              //ne rien faire avant le changement
           }

           @Override
           public void onTextChanged(CharSequence s, int start, int before, int count) {
                //rien à faire pendant le changement
           }
       });
       //initialisation du compteur de lettres
       compteurLettres.setText("0/" + nbreLettresAttendues);
       compteurLettres.setTextColor(ContextCompat.getColor(this, R.color.gris_neutre));
   }
   private int obtenirCouleurSelon(int nbreLettres){
       if (nbreLettres == nbreLettresAttendues){
           //parfait - vert
           return  ContextCompat.getColor(this, R.color.vert_succes);
       } else if (nbreLettres == nbreLettresAttendues - 1 || nbreLettres == nbreLettresAttendues - 2) {
           // presque juste - orange
           return  ContextCompat.getColor(this, R.color.orange_proche);
       } else if (nbreLettres > nbreLettresAttendues || nbreLettres < (nbreLettresAttendues -2)) {
           // trop grand nbre de lettres ou trop petit - rouge
           return  ContextCompat.getColor(this, R.color.rouge_erreur);
       }else{
           // Neutre - gris
           return  ContextCompat.getColor(this, R.color.gris_neutre);
       }
   }
   private void animerCompteur(){
       //1-on recupere l'animateur de la vue compteurLettres
       compteurLettres.animate()
               //2-agrandissement(effet pulse)
               .scaleX(1.1f)//agrandit horizontalement à 110% de la taille normale
               .scaleY(1.1f)//agrandit verticalement à 110% de la taille normale
               .setDuration(100)//cette transformation dure 100 millisecondes
               //3- retour à la taille normale
               .withEndAction(new Runnable() {// quand la premiere action se termine fait...
                   @Override
                   public void run() {
                       compteurLettres.animate()
                               .scaleX(1.0f)// retourne à 100% horizontalement
                               .scaleY(1.0f)// retourne à 100% horizontalement
                               .setDuration(100)//cette transformation dure 100 millisecondes
                               .start();// on demarre l'animation
                   }
               })
               .start();// on demarre la première animation
   }
}
