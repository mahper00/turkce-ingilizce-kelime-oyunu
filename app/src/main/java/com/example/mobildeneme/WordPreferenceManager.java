package com.example.mobildeneme;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.HashSet;
import java.util.Set;

public class WordPreferenceManager {

    private static final String PREFS_NAME = "marked_words_prefs";
    private static final String KEY_MARKED_WORDS = "marked_words";

    private final SharedPreferences sharedPreferences;

    public interface WordsCallback {
        void onWordsLoaded(Set<String> words);
        void onError(Exception error);
    }

    public WordPreferenceManager(Context context) {
        sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    // Add a marked word
    public void addMarkedWord(String word) {
        Set<String> currentWords = sharedPreferences.getStringSet(KEY_MARKED_WORDS, new HashSet<>());
        Set<String> updatedWords = new HashSet<>(currentWords);
        updatedWords.add(word);
        sharedPreferences.edit().putStringSet(KEY_MARKED_WORDS, updatedWords).apply();
    }

    // Remove a marked word
    public void removeMarkedWord(String word) {
        Set<String> currentWords = sharedPreferences.getStringSet(KEY_MARKED_WORDS, new HashSet<>());
        if (currentWords.contains(word)) {
            Set<String> updatedWords = new HashSet<>(currentWords);
            updatedWords.remove(word);
            sharedPreferences.edit().putStringSet(KEY_MARKED_WORDS, updatedWords).apply();
        }
    }

    // Clear all marked words
    public void clearMarkedWords() {
        sharedPreferences.edit().remove(KEY_MARKED_WORDS).apply();
    }

    // Fetch all marked words asynchronously (here done synchronously but wrapped in callback)
    public void getMarkedWords(WordsCallback callback) {
        try {
            Set<String> words = sharedPreferences.getStringSet(KEY_MARKED_WORDS, new HashSet<>());
            callback.onWordsLoaded(new HashSet<>(words));
        } catch (Exception e) {
            callback.onError(e);
        }
    }
}
