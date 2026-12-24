package com.example.whackamole;

import android.content.Intent;
import android.os.Bundle;
import android.widget.GridLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class GameActivity extends AppCompatActivity implements GameLogic.GameCallback {
    private GameLogic gameLogic;
    private Player player;
    private TextView scoreText, timerText;
    private ImageButton[] holes = new ImageButton[9];

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);
        scoreText = findViewById(R.id.scoreText);
        timerText = findViewById(R.id.timerText);
        GridLayout grid = findViewById(R.id.grid);
        for (int i = 0; i < 9; i++) {
            holes[i] = (ImageButton) grid.getChildAt(i);
            final int idx = i;
            holes[i].setOnClickListener(v -> gameLogic.whack(idx));
        }
        player = new Player("Player");
        gameLogic = new GameLogic(player, this);
        gameLogic.start();
    }

    @Override
    public void onMoleAppear(int index) {
        holes[index].setImageResource(R.drawable.img_with_mole);
    }

    @Override
    public void onMoleDisappear(int index) {
        holes[index].setImageResource(R.drawable.img_without_mole);
    }

    @Override
    public void onGameEnd(int score) {
        Intent intent = new Intent(this, PlayerActivity.class);
        intent.putExtra("score", score);
        startActivity(intent);
        finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (gameLogic != null) gameLogic.stop();
    }
}
