package com.example.whackamole;

import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class LeaderboardActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);
        LinearLayout container = findViewById(R.id.container);
        for (Leaderboard.Entry e : Leaderboard.getEntries()) {
            TextView tv = new TextView(this);
            tv.setText(e.name + "  -  " + e.score);
            tv.setTextSize(18);
            container.addView(tv);
        }
    }
}
