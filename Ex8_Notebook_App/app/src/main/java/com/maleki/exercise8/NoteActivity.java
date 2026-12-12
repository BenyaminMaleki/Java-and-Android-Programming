package com.maleki.exercise8;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.ComponentActivity;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class NoteActivity extends ComponentActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_note);

        EditText titleInput = findViewById(R.id.noteTitleInput);
        EditText contentInput = findViewById(R.id.noteContentInput);
        Button saveButton = findViewById(R.id.saveNoteButton);

        saveButton.setOnClickListener(v -> {

            String title = titleInput.getText().toString().trim();
            String content = contentInput.getText().toString().trim();

            if (title.isEmpty() || content.isEmpty()) {
                Toast.makeText(this,
                        "Please enter a title and note!",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            SharedPreferences preferences =
                    getSharedPreferences("NotebookPrefs", MODE_PRIVATE);

            String savedNotes =
                    preferences.getString("notes", "[]");

            try {
                JSONArray notes = new JSONArray(savedNotes);

                JSONObject note = new JSONObject();
                note.put("title", title);
                note.put("content", content);

                notes.put(note);

                preferences.edit()
                        .putString("notes", notes.toString())
                        .apply();

                Toast.makeText(this,
                        "Note saved!",
                        Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(this, MainActivity.class);
                startActivity(intent);
                finish();

            } catch (JSONException e) {
                Toast.makeText(this,
                        "Could not save note!",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}
