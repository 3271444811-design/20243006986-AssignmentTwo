package com.example.assignmenttwo;

import java.util.ArrayList;

public class Leaderboard {

    private static Leaderboard leaderboardInstance;

    private static final int MAX_LEADERBOARD_SIZE = 5;

    private final ArrayList<Player> leaderboard;

    private Leaderboard() {
        leaderboard = new ArrayList<>();
    }

    public static synchronized Leaderboard getInstance() {
        if (leaderboardInstance == null) {
            leaderboardInstance = new Leaderboard();
        }

        return leaderboardInstance;
    }

    /**
     * Adds a player, sorts scores from highest to lowest,
     * and keeps only the top five players.
     */
    public void updateLeaderboard(Player newPlayer) {
        leaderboard.add(newPlayer);

        leaderboard.sort((firstPlayer, secondPlayer) ->
                Integer.compare(
                        secondPlayer.getPlayerScore(),
                        firstPlayer.getPlayerScore()
                )
        );

        if (leaderboard.size() > MAX_LEADERBOARD_SIZE) {
            leaderboard.remove(
                    leaderboard.size() - 1
            );
        }
    }

    public ArrayList<Player> getLeaderboard() {
        return leaderboard;
    }
}
