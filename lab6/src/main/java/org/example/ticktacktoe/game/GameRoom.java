package org.example.ticktacktoe.game;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class GameRoom implements GameRoomInterface{

private String roomToken;
    private List<String> players;
    private boolean isFull;
    char board[] = new char[9];
    private boolean game_over = false;
    private String current_player;
    private String winner;
    private String looser;
    private String[] draw = new String[2];

    public GameRoom(String roomToken) {
        this.roomToken = roomToken;
        this.players = new ArrayList<>();
        this.isFull = false;
        Arrays.fill(board, ' ');
    }

    @Override
    public String getRoomToken() {
        return roomToken;
    }

    @Override
    public List<String> getPlayers() {
        return players;
    }

    @Override
    public boolean isFull() {
        return isFull;
    }

    @Override
    public boolean addPlayer(String player_token) {
        if (players.size() < 2) {
            players.add(player_token);
            current_player = player_token;
            if (players.size() == 2) {
                isFull = true;
            }
            return true;
        }
        return false;
    }

    @Override
    public boolean makeMove(String player, int move) {
        if (game_over || move < 1 || move > 9 || board[move - 1] != ' ' ) {
            return false;
        }

        if (!Objects.equals(player, current_player)) {
            return false;
        }

        if (Objects.equals(player, players.get(0)))
            board[move - 1] = 'x';
        else
            board[move - 1] = 'o';

        if (Objects.equals(current_player, players.get(0)))
            current_player = players.get(1);
        else
            current_player = players.get(0);

        if(isGameWon() == 'x') {
            winner = players.get(0);
            looser = players.get(1);
            game_over = true;
        }
        if(isGameWon() == 'o') {
            winner = players.get(1);
            looser = players.get(0);
            game_over = true;
        }
        if(isBoardFull()) {
            winner = "0";
            looser = "0";
            draw[0] = players.get(0);
            draw[1] = players.get(1);
            game_over = true;
        }
        return true;
    }

    @Override
    public boolean isGameOver() {
        return game_over;
    }

    @Override
    public String getWinner() {
        return winner;
    }

    @Override
    public String getLooser(){
        return looser;
    }

    @Override
    public String[] getDraw(){
        if(Objects.equals(winner, "0") && Objects.equals(looser, "0")) {
            return new String[] {players.get(0), players.get(1)};
        }
        return null;
    }

    @Override
    public char[] getBoard() {
        return board.clone();
    }

    @Override
    public String getCurrentPlayer() {
        return current_player;
    }

    private char isGameWon() {
        int[][] winning_positions = {{0,1,2}, {3,4,5}, {6,7,8}, {0,3,6}, {1,4,7}, {2,5,8}, {0,4,8}, {2,4,6}};
        for (int i = 0; i < 8; i++) {
            int j=0;
            if((board[winning_positions[i][j]] == board[winning_positions[i][j+1]]) &&
                    (board[winning_positions[i][j+1]] == board[winning_positions[i][j+2]]) &&
                    board[winning_positions[i][j]] == 'x') {
                return 'x';
            }
            if((board[winning_positions[i][j]] == board[winning_positions[i][j+1]]) &&
                    (board[winning_positions[i][j+1]] == board[winning_positions[i][j+2]]) &&
                    board[winning_positions[i][j]] == 'o') {
                return 'o';
            }
        }
        return '=';
    }
    private boolean isBoardFull() {
        int count = 0;
        for (int i = 0; i < 9; i++) {
            if (board[i] != ' ') {
                count++;
            }
        }
        return count == 9;
    }

}
