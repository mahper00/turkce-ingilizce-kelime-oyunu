package com.example.mobildeneme;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.FrameLayout;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class MainActivity extends AppCompatActivity {

    Button easyBtn, mediumBtn, hardBtn, markedWordsBtn, logoutBtn;
    FrameLayout mainLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Keep FirebaseAuth login check
        if (FirebaseAuth.getInstance().getCurrentUser() == null) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        setContentView(R.layout.activity_main);

        mainLayout = findViewById(R.id.mainLayout);

        easyBtn = findViewById(R.id.easyBtn);
        mediumBtn = findViewById(R.id.mediumBtn);
        hardBtn = findViewById(R.id.hardBtn);
        markedWordsBtn = findViewById(R.id.markedWordsBtn);
        logoutBtn = findViewById(R.id.buttonLogout);

        mainLayout.setBackgroundColor(Color.parseColor("#fed340"));

        easyBtn.setOnClickListener(v -> startActivity(new Intent(this, EasyActivity.class)));
        mediumBtn.setOnClickListener(v -> startActivity(new Intent(this, MediumActivity.class)));
        hardBtn.setOnClickListener(v -> startActivity(new Intent(this, HardActivity.class)));
        markedWordsBtn.setOnClickListener(v -> startActivity(new Intent(this, MarkedWordsActivity.class)));

        logoutBtn.setOnClickListener(v -> {
            FirebaseAuth.getInstance().signOut();
            startActivity(new Intent(MainActivity.this, LoginActivity.class));
            finish();
        });

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
    }
}
