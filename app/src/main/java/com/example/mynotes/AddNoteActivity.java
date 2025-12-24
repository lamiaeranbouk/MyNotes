package com.example.mynotes;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.appcompat.app.AppCompatActivity;

public class AddNoteActivity extends AppCompatActivity {

    private EditText editNom, editDescription, editDate;
    private Spinner spinnerPriorite;
    private Button btnEnregistrer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_note);

        // Initialiser les vues
        editNom = findViewById(R.id.editNom);
        editDescription = findViewById(R.id.editDescription);
        editDate = findViewById(R.id.editDate);
        spinnerPriorite = findViewById(R.id.spinnerPriorite);
        btnEnregistrer = findViewById(R.id.btnEnregistrer);

        // Configurer le Spinner
        String[] priorites = {"Basse", "Moyenne", "Haute"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, priorites);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerPriorite.setAdapter(adapter);

        // Bouton enregistrer
        btnEnregistrer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nom = editNom.getText().toString();
                String description = editDescription.getText().toString();
                String date = editDate.getText().toString();
                String priorite = spinnerPriorite.getSelectedItem().toString();

                // Créer un Intent pour retourner les données
                Intent resultIntent = new Intent();
                resultIntent.putExtra("nom", nom);
                resultIntent.putExtra("description", description);
                resultIntent.putExtra("date", date);
                resultIntent.putExtra("priorite", priorite);

                // Retourner le résultat
                setResult(RESULT_OK, resultIntent);
                finish(); // Fermer cette activité
            }
        });
    }
}
