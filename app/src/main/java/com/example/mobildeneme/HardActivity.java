package com.example.mobildeneme;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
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

public class HardActivity extends AppCompatActivity {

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
        setContentView(R.layout.activity_hard);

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
                Toast.makeText(this.peekAvailableContext(), "Kelime işaretlendi: " + markedWord, Toast.LENGTH_SHORT).show();
            }
        });

        backButton.setOnClickListener(v -> showExitConfirmation());
    }

    private List<Word> getWords() {
        return getHardWords();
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

    private List<Word> getHardWords() {
        return new ArrayList<>(List.of(
                new Word("mürekkep", "ink"),
                new Word("sürekli", "constantly"),
                new Word("tercüman", "interpreter"),
                new Word("büyüteç", "magnifying glass"),
                new Word("atlatmak", "circumvent"),
                new Word("meydana gelmek", "emerge"),
                new Word("karşılık gelmek", "correspond"),
                new Word("açık", "explicit"),
                new Word("sadece", "solely"),
                new Word("çıkarım", "inference"),
                new Word("hayati", "crucial"),
                new Word("gözlemlemek", "observe"),
                new Word("içgüdü", "instinct"),
                new Word("vicdan", "conscience"),
                new Word("türetmek", "derive"),
                new Word("ayrımcılık yapmak", "discriminate"),
                new Word("duyarlılık", "sensitivity"),
                new Word("girişimcilik", "entrepreneurship"),
                new Word("tahmin", "prediction"),
                new Word("uygulama", "implementation"),
                new Word("içermek", "contain"),
                new Word("kararlılık", "determination"),
                new Word("tahmin etmek", "estimate"),
                new Word("bağlanmak", "attribute"),
                new Word("takviye", "reinforcement"),
                new Word("kümeleme", "clustering"),
                new Word("yorumlama", "interpretation"),
                new Word("başarısızlık", "failure"),
                new Word("ilgili", "relevant"),
                new Word("geriye kalmak", "remain"),
                new Word("değiştirmemek", "unalter"),
                new Word("dönüşüm", "transformation"),
                new Word("tutarlılık", "consistency"),
                new Word("farkındalık", "awareness"),
                new Word("özdeşleşme", "identification"),
                new Word("kapsayıcılık", "inclusiveness"),
                new Word("yerine geçmek", "substitute"),
                new Word("anlamlandırma", "interpretation"),
                new Word("hafıza teknikleri", "mnemonics"),
                new Word("artış", "increment"),
                new Word("yayılma", "proliferation"),
                new Word("uygulamak", "execute"),
                new Word("zorunluluk", "imperative"),
                new Word("sahtekarlık", "fraud"),
                new Word("beyan etmek", "declare"),
                new Word("gözlem", "observation"),
                new Word("tecrübe", "experience"),
                new Word("ata", "ancestor"),
                new Word("soyundan gelen/torun", "descendant"),
                new Word("reçete etmek", "prescribe")
        ));
    }

}
