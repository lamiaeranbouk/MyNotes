package com.example.mynotes;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class NoteListActivity extends AppCompatActivity {

    private ListView listViewNotes;
    private Button btnAjouter;
    private ArrayList<Note> listeNotes;
    private NoteAdapter adapter;
    private static final int REQUEST_CODE_ADD_NOTE = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialiser les vues
        listViewNotes = findViewById(R.id.listViewNotes);
        btnAjouter = findViewById(R.id.btnAjouter);

        // Initialiser la liste
        listeNotes = new ArrayList<>();
        adapter = new NoteAdapter(this, listeNotes);
        listViewNotes.setAdapter(adapter);

        // Bouton ajouter - Intent explicite avec startActivityForResult
        btnAjouter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(NoteListActivity.this, AddNoteActivity.class);
                startActivityForResult(intent, REQUEST_CODE_ADD_NOTE);
            }
        });

        // Clic sur une note pour voir les détails
        listViewNotes.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Note note = listeNotes.get(position);
                Intent intent = new Intent(NoteListActivity.this, DetailsNoteActivity.class);

                // Passer les données avec putExtra
                intent.putExtra("nom", note.getNom());
                intent.putExtra("description", note.getDescription());
                intent.putExtra("date", note.getDate());
                intent.putExtra("priorite", note.getPriorite());

                startActivity(intent);
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        // Vérifier si c'est le retour de AddNoteActivity
        if (requestCode == REQUEST_CODE_ADD_NOTE && resultCode == RESULT_OK && data != null) {
            // Récupérer les données
            String nom = data.getStringExtra("nom");
            String description = data.getStringExtra("description");
            String date = data.getStringExtra("date");
            String priorite = data.getStringExtra("priorite");

            // Ajouter la nouvelle note
            Note nouvelleNote = new Note(nom, description, date, priorite);
            listeNotes.add(nouvelleNote);
            adapter.notifyDataSetChanged();
        }
    }
}
