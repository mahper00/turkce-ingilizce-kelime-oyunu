package com.example.mobildeneme;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Random;

public class EasyActivity extends AppCompatActivity {

    private TextView wordText, livesText;
    private Button[] optionButtons = new Button[4];
    private Button favoriteButton, backButton;
    private List<Word> wordList;
    private Word currentWord;
    private int lives = 5;
    private WordPreferenceManager wordPreferenceManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_easy);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        wordText = findViewById(R.id.wordText);
        livesText = findViewById(R.id.livesText);
        optionButtons[0] = findViewById(R.id.option1);
        optionButtons[1] = findViewById(R.id.option2);
        optionButtons[2] = findViewById(R.id.option3);
        optionButtons[3] = findViewById(R.id.option4);
        favoriteButton = findViewById(R.id.favoriteButton);
        backButton = findViewById(R.id.backButton);

        wordPreferenceManager = new WordPreferenceManager(this);

        wordList = getWords();
        Collections.shuffle(wordList);
        updateLives();
        loadNextWord();

        for (Button optionButton : optionButtons) {
            optionButton.setOnClickListener(v -> checkAnswer(((Button) v).getText().toString()));
        }

        favoriteButton.setOnClickListener(v -> {
            if (currentWord != null) {
                String markedWord = currentWord.turkish + " - " + currentWord.english;
                wordPreferenceManager.addMarkedWord(markedWord);
                Toast.makeText(this, "Kelime işaretlendi: " + markedWord, Toast.LENGTH_SHORT).show();
            }
        });

        backButton.setOnClickListener(v -> showExitConfirmation());
    }

    private void checkAnswer(String selectedAnswer) {
        if (currentWord != null && selectedAnswer.equals(currentWord.english)) {
            Toast.makeText(this, "Tebrikler!", Toast.LENGTH_SHORT).show();
        } else {
            lives--;
            updateLives();
            Toast.makeText(this, "Yanlış bildiniz. Doğru cevap: " + currentWord.english, Toast.LENGTH_SHORT).show();
            if (lives <= 0) {
                showGameOver();
                return;
            }
        }

        new Handler().postDelayed(this::loadNextWord, 1000);
    }

    private void updateLives() {
        StringBuilder livesBuilder = new StringBuilder("  ");
        for (int i = 0; i < lives; i++) {
            livesBuilder.append("❤️");
        }
        livesText.setText(livesBuilder.toString());
    }

    private void loadNextWord() {
        if (wordList.isEmpty()) {
            Toast.makeText(this, "Tebrikler, tüm kelimeleri tamamladınız!", Toast.LENGTH_LONG).show();
            return;
        }

        currentWord = wordList.remove(0);
        wordText.setText(currentWord.turkish);

        List<String> options = new ArrayList<>();
        options.add(currentWord.english);

        while (options.size() < 4) {
            String randomWord = getRandomEnglishWord();
            if (!options.contains(randomWord)) {
                options.add(randomWord);
            }
        }

        Collections.shuffle(options);
        for (int i = 0; i < 4; i++) {
            optionButtons[i].setText(options.get(i));
        }
    }

    private String getRandomEnglishWord() {
        List<Word> allWords = getWords();
        Random rand = new Random();
        return allWords.get(rand.nextInt(allWords.size())).english;
    }

    private void showGameOver() {
        new AlertDialog.Builder(this)
                .setTitle("Oyun Bitti")
                .setMessage("Can hakkınız kalmadı.")
                .setCancelable(false)
                .setPositiveButton("Ana Menüye Dön", (dialog, which) -> finish())
                .show();
    }

    private void showExitConfirmation() {
        new AlertDialog.Builder(this)
                .setTitle("Çıkmak istiyor musunuz?")
                .setMessage("Ana menüye dönmek istediğinizden emin misiniz?")
                .setPositiveButton("Evet", (dialog, which) -> finish())
                .setNegativeButton("Hayır", null)
                .show();
    }

    private List<Word> getWords() {
        return new ArrayList<>(List.of(
                new Word("elma", "apple"), new Word("kitap", "book"), new Word("masa", "table"),
                new Word("araba", "car"), new Word("su", "water"), new Word("ev", "house"),
                new Word("kalem", "pen"), new Word("okul", "school"), new Word("defter", "notebook"),
                new Word("çanta", "bag"), new Word("süt", "milk"), new Word("ekmek", "bread"),
                new Word("kedi", "cat"), new Word("köpek", "dog"), new Word("anne", "mother"),
                new Word("baba", "father"), new Word("el", "hand"), new Word("ayak", "foot"),
                new Word("göz", "eye"), new Word("burun", "nose"), new Word("kulak", "ear"),
                new Word("ağaç", "tree"), new Word("çiçek", "flower"), new Word("güneş", "sun"),
                new Word("ay", "moon"), new Word("yıldız", "star"), new Word("göl", "lake"),
                new Word("deniz", "sea"), new Word("gökyüzü", "sky"), new Word("yağmur", "rain"),
                new Word("kar", "snow"), new Word("balık", "fish"), new Word("kuş", "bird"),
                new Word("top", "ball"), new Word("renk", "color"), new Word("yeşil", "green"),
                new Word("kırmızı", "red"), new Word("mavi", "blue"), new Word("sarı", "yellow"),
                new Word("beyaz", "white"), new Word("siyah", "black"), new Word("mutlu", "happy"),
                new Word("üzgün", "sad"), new Word("güzel", "beautiful"), new Word("çirkin", "ugly"),
                new Word("iyi", "good"), new Word("kötü", "bad"), new Word("soğuk", "cold"),
                new Word("sıcak", "hot")
        ));
    }
}


