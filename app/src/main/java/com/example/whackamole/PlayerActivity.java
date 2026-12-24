package com.example.whackamole;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class PlayerActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);
        int score = getIntent().getIntExtra("score", 0);
        EditText nameInput = findViewById(R.id.nameInput);
        Button save = findViewById(R.id.btnSave);
        save.setOnClickListener(v -> {
            String name = nameInput.getText().toString().trim();
            if (name.isEmpty()) name = "Player";
            Leaderboard.add(name, score);
            startActivity(new Intent(this, LeaderboardActivity.class));
            finish();
        });
    }
}
