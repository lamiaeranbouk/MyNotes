package com.example.mynotes;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailsNoteActivity extends AppCompatActivity {

    private TextView txtDetailNom, txtDetailDescription, txtDetailDate, txtDetailPriorite;
    private Button btnRetour;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details_note);

        // Initialiser les vues
        txtDetailNom = findViewById(R.id.txtDetailNom);
        txtDetailDescription = findViewById(R.id.txtDetailDescription);
        txtDetailDate = findViewById(R.id.txtDetailDate);
        txtDetailPriorite = findViewById(R.id.txtDetailPriorite);
        btnRetour = findViewById(R.id.btnRetour);

        // Récupérer les données de l'Intent
        Intent intent = getIntent();
        String nom = intent.getStringExtra("nom");
        String description = intent.getStringExtra("description");
        String date = intent.getStringExtra("date");
        String priorite = intent.getStringExtra("priorite");

        // Afficher les données
        txtDetailNom.setText(nom);
        txtDetailDescription.setText(description);
        txtDetailDate.setText(date);
        txtDetailPriorite.setText(priorite);

        // Bouton retour
        btnRetour.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Fermer cette activité et retourner à la précédente
            }
        });
    }
}
