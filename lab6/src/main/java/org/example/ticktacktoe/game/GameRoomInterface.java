package org.example.ticktacktoe.game;

import java.util.List;

public interface GameRoomInterface {

    String getRoomToken();

    List<String> getPlayers();

    boolean isFull();

    boolean addPlayer(String player_token);

    boolean makeMove(String player, int move);

    boolean isGameOver();

    String getWinner();

    String getLooser();

    String[] getDraw();

    char[] getBoard();

    String getCurrentPlayer();
}
