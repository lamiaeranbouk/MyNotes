package com.example.mynotes;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.ArrayList;

public class NoteAdapter extends BaseAdapter {
    private Context context;
    private ArrayList<Note> notes;

    public NoteAdapter(Context context, ArrayList<Note> notes) {
        this.context = context;
        this.notes = notes;
    }

    @Override
    public int getCount() {
        return notes.size();
    }

    @Override
    public Object getItem(int position) {
        return notes.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            LayoutInflater inflater = LayoutInflater.from(context);
            convertView = inflater.inflate(R.layout.item_note, parent, false);
        }

        Note note = notes.get(position);

        TextView txtNom = convertView.findViewById(R.id.txtNom);
        TextView txtDate = convertView.findViewById(R.id.txtDate);
        TextView txtPriorite = convertView.findViewById(R.id.txtPriorite);

        txtNom.setText(note.getNom());
        txtDate.setText(note.getDate());
        txtPriorite.setText(note.getPriorite());

        // Couleur de fond selon la priorité
        switch(note.getPriorite()) {
            case "Haute":
                convertView.setBackgroundColor(Color.parseColor("#FFCCCC"));
                txtPriorite.setBackgroundColor(Color.parseColor("#FF0000"));
                txtPriorite.setTextColor(Color.WHITE);
                break;
            case "Moyenne":
                convertView.setBackgroundColor(Color.parseColor("#FFFFCC"));
                txtPriorite.setBackgroundColor(Color.parseColor("#FFA500"));
                txtPriorite.setTextColor(Color.WHITE);
                break;
            case "Basse":
                convertView.setBackgroundColor(Color.parseColor("#CCFFCC"));
                txtPriorite.setBackgroundColor(Color.parseColor("#4CAF50"));
                txtPriorite.setTextColor(Color.WHITE);
                break;
        }

        return convertView;
    }

}
