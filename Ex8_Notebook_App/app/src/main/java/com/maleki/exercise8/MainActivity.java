package com.maleki.exercise8;
import android.widget.Button;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.ComponentActivity;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class MainActivity extends ComponentActivity {

    private ArrayList<String> noteTitles;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ListView notesList = findViewById(R.id.notesList);
        Button addNoteButton = findViewById(R.id.addNoteButton);

        noteTitles = new ArrayList<>();

        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                noteTitles
        );

        notesList.setAdapter(adapter);

        loadNotes();

        addNoteButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, NoteActivity.class);
            startActivity(intent);
        });

        notesList.setOnItemClickListener((parent, view, position, id) -> {
            Toast.makeText(this,
                    "Selected: " + noteTitles.get(position),
                    Toast.LENGTH_SHORT).show();
        });
    }

    private void loadNotes() {

        SharedPreferences preferences =
                getSharedPreferences("NotebookPrefs", MODE_PRIVATE);

        String savedNotes =
                preferences.getString("notes", "[]");

        noteTitles.clear();

        try {
            JSONArray notes = new JSONArray(savedNotes);

            for (int i = 0; i < notes.length(); i++) {
                JSONObject note = notes.getJSONObject(i);

                String title = note.getString("title");
                String content = note.getString("content");

                noteTitles.add(title + "\n" + content);
            }

        } catch (JSONException e) {
            Toast.makeText(this,
                    "Could not load notes!",
                    Toast.LENGTH_SHORT).show();
        }

        adapter.notifyDataSetChanged();
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (adapter != null) {
            loadNotes();
        }
    }
}
