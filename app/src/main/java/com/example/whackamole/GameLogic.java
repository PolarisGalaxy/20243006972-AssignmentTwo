package com.example.whackamole;

import android.os.Handler;
import java.util.Random;

public class GameLogic {
    public static final int MOLE_DISPLAY_TIME = 1000;
    public static final int GAME_DURATION = 30000;
    private Mole[] moles = new Mole[9];
    private Player player;
    private Handler handler = new Handler();
    private Runnable moleRunnable;
    private Random random = new Random();
    private boolean running = false;
    private GameCallback callback;

    public interface GameCallback {
        void onMoleAppear(int index);
        void onMoleDisappear(int index);
        void onGameEnd(int score);
    }

    public GameLogic(Player player, GameCallback callback) {
        this.player = player;
        this.callback = callback;
        for (int i = 0; i < 9; i++) moles[i] = new Mole(i);
    }

    public void start() {
        running = true;
        moleRunnable = new Runnable() {
            @Override
            public void run() {
                if (!running) return;
                // hide previous
                for (int i = 0; i < 9; i++) {
                    if (moles[i].isVisible()) {
                        moles[i].setVisible(false);
                        callback.onMoleDisappear(i);
                    }
                }
                int idx = random.nextInt(9);
                moles[idx].setVisible(true);
                moles[idx].setAppearTime(System.currentTimeMillis());
                callback.onMoleAppear(idx);
                handler.postDelayed(this, MOLE_DISPLAY_TIME);
            }
        };
        handler.post(moleRunnable);
        new android.os.CountDownTimer(GAME_DURATION, 1000) {
            public void onTick(long millisUntilFinished) {}
            public void onFinish() { stop(); callback.onGameEnd(player.getScore()); }
        }.start();
    }

    public void whack(int index) {
        if (moles[index].isVisible()) {
            moles[index].setVisible(false);
            player.incrementScore();
            callback.onMoleDisappear(index);
        }
    }

    public void stop() {
        running = false;
        handler.removeCallbacks(moleRunnable);
    }

    public Player getPlayer() { return player; }
}
