package org.example.ticktacktoe.game;

public class PlayerStats {
    private String player_token;
    private int games_played;
    private int games_won;
    private int games_lost;
    public PlayerStats(String player_token, int games_played, int games_won, int games_lost) {
        this.player_token = player_token;
        this.games_played = games_played;
        this.games_won = games_won;
        this.games_lost = games_lost;
    }

    public String getPlayerToken() {
        return player_token;
    }

    public int getGamesWon() {
        return games_won;
    }

    public int getGamesPlayed() {
        return games_played;
    }

    public int getGamesLost() {
        return games_lost;
    }

    public void setGames_played(int games_played) {
        this.games_played = games_played;
    }

    public void setGames_won(int games_won) {
        this.games_won = games_won;
    }

    public void setGames_lost(int games_lost) {
        this.games_lost = games_lost;
    }

    @Override
    public String toString() {
        return "Player: " + player_token + " stats:\n [P: " + games_played + "][W: " + games_won + "] [L: " + games_lost + "]";
    }
}
