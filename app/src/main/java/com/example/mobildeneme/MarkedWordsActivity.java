package com.example.mobildeneme;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class MarkedWordsActivity extends AppCompatActivity {

    private ListView listView;
    private Button backButton, clearButton;
    private ArrayAdapter<String> adapter;
    private ArrayList<String> wordList;

    private SharedPreferences sharedPreferences;
    private static final String PREFS_NAME = "marked_words_prefs";
    private static final String KEY_MARKED_WORDS = "marked_words";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_marked_words);

        listView = findViewById(R.id.markedWordsListView);
        backButton = findViewById(R.id.backButton);
        clearButton = findViewById(R.id.clearButton);

        wordList = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, wordList);
        listView.setAdapter(adapter);

        sharedPreferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        loadMarkedWords();

        backButton.setOnClickListener(v -> {
            startActivity(new Intent(MarkedWordsActivity.this, MainActivity.class));
            finish();
        });

        clearButton.setOnClickListener(v -> {
            // Clear SharedPreferences and update list
            sharedPreferences.edit().remove(KEY_MARKED_WORDS).apply();
            wordList.clear();
            adapter.notifyDataSetChanged();
            Toast.makeText(MarkedWordsActivity.this, "Tüm kelimeler silindi.", Toast.LENGTH_SHORT).show();
        });
    }

    private void loadMarkedWords() {
        Set<String> savedWords = sharedPreferences.getStringSet(KEY_MARKED_WORDS, new HashSet<>());
        wordList.clear();
        wordList.addAll(savedWords);
        adapter.notifyDataSetChanged();
    }
}
