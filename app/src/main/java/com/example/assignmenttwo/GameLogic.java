package com.example.assignmenttwo;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Random;

public class GameLogic {

    private static final long MOLE_DISPLAY_TIME = 1000L;
    private static final long GAME_DURATION = 30000L;

    private int currentScore;
    private int timeRemaining;
    private int currentMoleIndex;

    private final Handler moleHandler =
            new Handler(Looper.getMainLooper());
    private Runnable moleRunnable;
    private CountDownTimer gameTimer;

    private final Random random;
    private final ArrayList<Mole> moles;

    private final TextView scoreTextView;
    private final TextView timerTextView;

    private boolean isGameRunning;
    private final Context context;

    public GameLogic(
            Context context,
            ArrayList<ImageView> moleViews,
            TextView scoreText,
            TextView timerText
    ) {
        this.context = context;
        this.scoreTextView = scoreText;
        this.timerTextView = timerText;

        this.random = new Random();
        this.moles = new ArrayList<>();
        this.currentMoleIndex = -1;
        this.isGameRunning = false;

        for (int index = 0; index < moleViews.size(); index++) {
            Mole mole = new Mole(index, moleViews.get(index));
            moles.add(mole);

            mole.getImageView().setOnClickListener(
                    view -> handleMoleClick(mole)
            );
        }
    }

    /**
     * Resets and starts a new 30-second game.
     */
    public void startGame() {
        stopGame();

        currentScore = 0;
        timeRemaining = (int) (GAME_DURATION / 1000);
        currentMoleIndex = -1;
        isGameRunning = true;

        hideMole();
        updateScoreText();
        timerTextView.setText("Timer: " + timeRemaining);

        startTimer();
        startMoleLoop();
    }

    /**
     * Stops all callbacks when the Activity is destroyed.
     */
    public void stopGame() {
        isGameRunning = false;
        stopMoleLoop();

        if (gameTimer != null) {
            gameTimer.cancel();
            gameTimer = null;
        }
    }

    private void startTimer() {
        if (gameTimer != null) {
            gameTimer.cancel();
        }

        gameTimer = new CountDownTimer(GAME_DURATION, 1000) {

            @Override
            public void onTick(long millisUntilFinished) {
                timeRemaining = (int) (millisUntilFinished / 1000);
                timerTextView.setText("Timer: " + timeRemaining);
            }

            @Override
            public void onFinish() {
                timeRemaining = 0;
                isGameRunning = false;

                timerTextView.setText("Timer: 0");
                stopMoleLoop();

                Intent intent = new Intent(context, PlayerActivity.class);
                intent.putExtra("FINAL_SCORE", currentScore);
                context.startActivity(intent);

                if (context instanceof Activity) {
                    ((Activity) context).finish();
                }
            }
        };

        gameTimer.start();
    }

    private void startMoleLoop() {
        if (moleRunnable != null) {
            moleHandler.removeCallbacks(moleRunnable);
        }

        moleRunnable = new Runnable() {
            @Override
            public void run() {
                if (!isGameRunning) {
                    return;
                }

                int randomIndex = random.nextInt(moles.size());
                showMole(randomIndex);

                moleHandler.postDelayed(this, MOLE_DISPLAY_TIME);
            }
        };

        moleHandler.post(moleRunnable);
    }

    private void stopMoleLoop() {
        if (moleRunnable != null) {
            moleHandler.removeCallbacks(moleRunnable);
        }

        hideMole();
    }

    private void showMole(int index) {
        hideMole();

        Mole mole = moles.get(index);
        mole.setVisible(true);
        currentMoleIndex = index;
    }

    private void hideMole() {
        for (Mole mole : moles) {
            mole.setVisible(false);
        }

        currentMoleIndex = -1;
    }

    private void handleMoleClick(Mole mole) {
        if (!isGameRunning || !mole.isVisible()) {
            return;
        }

        if (mole.getIndex() != currentMoleIndex) {
            return;
        }

        currentScore++;
        updateScoreText();

        mole.setVisible(false);
        currentMoleIndex = -1;
    }

    private void updateScoreText() {
        scoreTextView.setText("Score: " + currentScore);
    }
}
