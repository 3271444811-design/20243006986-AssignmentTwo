package com.example.assignmenttwo;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class LeaderboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);

        int[] avatarViewIds = {
                R.id.iv_leaderboard_avatar1,
                R.id.iv_leaderboard_avatar2,
                R.id.iv_leaderboard_avatar3,
                R.id.iv_leaderboard_avatar4,
                R.id.iv_leaderboard_avatar5
        };

        int[] nameViewIds = {
                R.id.tv_leaderboard_name1,
                R.id.tv_leaderboard_name2,
                R.id.tv_leaderboard_name3,
                R.id.tv_leaderboard_name4,
                R.id.tv_leaderboard_name5
        };

        int[] scoreViewIds = {
                R.id.tv_leaderboard_score1,
                R.id.tv_leaderboard_score2,
                R.id.tv_leaderboard_score3,
                R.id.tv_leaderboard_score4,
                R.id.tv_leaderboard_score5
        };

        ArrayList<Player> players = Leaderboard.getInstance()
                .getLeaderboard();

        for (int index = 0; index < avatarViewIds.length; index++) {
            ImageView avatarView = findViewById(avatarViewIds[index]);
            TextView nameView = findViewById(nameViewIds[index]);
            TextView scoreView = findViewById(scoreViewIds[index]);

            if (index < players.size()) {
                Player player = players.get(index);

                avatarView.setImageDrawable(player.getPlayerAvatar());
                nameView.setText(player.getPlayerName() + " scored:");
                scoreView.setText(String.valueOf(player.getPlayerScore()));

                avatarView.setVisibility(View.VISIBLE);
            } else {
                avatarView.setVisibility(View.INVISIBLE);
                nameView.setText("");
                scoreView.setText("");
            }
        }
    }
}