package com.example.mobildeneme;

import android.content.Context;

import java.util.ArrayList;

public class WordStorage {
    private static final ArrayList<Word> wordList = new ArrayList<>();

    public static void addWord(Word word) {
        wordList.add(word);
    }

    public static ArrayList<Word> getWordList() {
        return wordList;
    }

    public static void clear() {
        wordList.clear();
    }
}

