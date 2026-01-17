package com.example.mobildeneme;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class WordDatabaseHelper {

    private static final String PREFS_NAME = "marked_words_prefs";
    private static final String KEY_MARKED_WORDS = "marked_words";

    private SharedPreferences sharedPreferences;

    public WordDatabaseHelper(Context context) {
        sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    // Adds a word to SharedPreferences
    public void addWord(Word word) {
        Set<String> currentWords = sharedPreferences.getStringSet(KEY_MARKED_WORDS, new HashSet<>());

        // Make a mutable copy of the set
        Set<String> updatedWords = new HashSet<>(currentWords);

        // Store word as "turkish - english"
        String wordString = word.turkish + " - " + word.english;
        updatedWords.add(wordString);

        sharedPreferences.edit().putStringSet(KEY_MARKED_WORDS, updatedWords).apply();
    }

    // Returns all words as a list of Word objects
    public ArrayList<Word> getAllWords() {
        Set<String> savedWords = sharedPreferences.getStringSet(KEY_MARKED_WORDS, new HashSet<>());
        ArrayList<Word> wordList = new ArrayList<>();

        for (String combined : savedWords) {
            String[] parts = combined.split(" - ", 2);
            if (parts.length == 2) {
                wordList.add(new Word(parts[0], parts[1]));
            }
        }
        return wordList;
    }

    // Clears all stored words
    public void clearWords() {
        sharedPreferences.edit().remove(KEY_MARKED_WORDS).apply();
    }
}
