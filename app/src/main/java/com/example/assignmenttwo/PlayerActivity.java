package com.example.assignmenttwo;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class PlayerActivity extends AppCompatActivity {

    private TextView tv_playerscore;
    private EditText et_playername;
    private RadioGroup rg_avatar;

    private int finalScore;
    private Leaderboard leaderboardInstance;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        tv_playerscore = findViewById(R.id.tv_playerscore);
        et_playername = findViewById(R.id.et_playername);
        rg_avatar = findViewById(R.id.rg_avatar);

        finalScore = getIntent().getIntExtra("FINAL_SCORE", 0);
        tv_playerscore.setText("Score: " + finalScore);

        leaderboardInstance = Leaderboard.getInstance();
    }

    /**
     * Saves the player's result and opens the leaderboard.
     */
    public void onClickSubmit(View view) {
        String playerName = et_playername.getText()
                .toString()
                .trim();

        if (playerName.isEmpty()) {
            et_playername.setError("Please enter your name");
            et_playername.requestFocus();
            return;
        }

        int selectedAvatarId = rg_avatar.getCheckedRadioButtonId();
        int avatarResourceId = getAvatarResourceId(selectedAvatarId);

        Drawable playerAvatar = ContextCompat.getDrawable(
                this,
                avatarResourceId
        );

        Player newPlayer = new Player(
                playerName,
                playerAvatar,
                finalScore
        );

        leaderboardInstance.updateLeaderboard(newPlayer);

        Intent intent = new Intent(this, LeaderboardActivity.class);
        startActivity(intent);

        finish();
    }

    private int getAvatarResourceId(int selectedAvatarId) {
        if (selectedAvatarId == R.id.rb_blue) {
            return R.drawable.img_blue_mole;
        } else if (selectedAvatarId == R.id.rb_orange) {
            return R.drawable.img_orange_mole;
        } else if (selectedAvatarId == R.id.rb_green) {
            return R.drawable.img_green_mole;
        } else if (selectedAvatarId == R.id.rb_purple) {
            return R.drawable.img_purple_mole;
        } else if (selectedAvatarId == R.id.rb_pink) {
            return R.drawable.img_pink_mole;
        } else {
            return R.drawable.img_grey_mole;
        }
    }
}