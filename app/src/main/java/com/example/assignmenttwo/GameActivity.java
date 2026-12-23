package com.example.assignmenttwo;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class GameActivity extends AppCompatActivity {

    private GameLogic gameLogic;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        TextView scoreTextView = findViewById(R.id.tv_score_text);
        TextView timerTextView = findViewById(R.id.tv_timer_text);

        int[] moleViewIds = {
                R.id.iv_without_mole_01,
                R.id.iv_without_mole_02,
                R.id.iv_without_mole_03,
                R.id.iv_without_mole_04,
                R.id.iv_without_mole_05,
                R.id.iv_without_mole_06,
                R.id.iv_without_mole_07,
                R.id.iv_without_mole_08,
                R.id.iv_without_mole_09
        };

        ArrayList<ImageView> moleViews = new ArrayList<>();

        for (int moleViewId : moleViewIds) {
            ImageView moleView = findViewById(moleViewId);
            moleViews.add(moleView);
        }

        gameLogic = new GameLogic(
                this,
                moleViews,
                scoreTextView,
                timerTextView
        );

        gameLogic.startGame();
    }

    @Override
    protected void onDestroy() {
        if (gameLogic != null) {
            gameLogic.stopGame();
        }

        super.onDestroy();
    }
}