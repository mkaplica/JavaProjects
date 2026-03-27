package org.example.ticktacktoe.server;

import org.example.ticktacktoe.game.Game;
import org.example.ticktacktoe.game.GameRoom;
import org.example.ticktacktoe.game.PlayerStats;
import org.example.ticktacktoe.util.TokenGenerator;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

public class GameImpl extends UnicastRemoteObject implements Game {
    private List<GameRoom> gameRooms;
    private List<PlayerStats> playerStats = new ArrayList<>();
    private int port = 1024;

    public GameImpl() throws RemoteException {
        super();
        this.gameRooms = new ArrayList<>();
    }

    @Override
    public int getPort() throws RemoteException {
        return port;
    }

    @Override
    public void setPort(int port) throws RemoteException {
        this.port = port;
    }

    @Override
    public void createRoom() throws RemoteException {
        String roomToken = TokenGenerator.generateToken(8);
        GameRoom newRoom = new GameRoom(roomToken);
        gameRooms.add(newRoom);
        System.out.println("Room created: " + roomToken);
    }

    @Override
    public List<String> getAvailableRooms() throws RemoteException {
        List<String> availableRooms = new ArrayList<>();
        for (GameRoom room : gameRooms) {
            if (!room.isFull()) {
                availableRooms.add(room.getRoomToken());
            }
        }
        return availableRooms;
    }

    @Override
    public boolean joinRoom(String playerToken, String roomToken) throws RemoteException {
        for (GameRoom room : gameRooms) {
            if (room.getRoomToken().equals(roomToken) && !room.isFull()) {
                return room.addPlayer(playerToken);
            }
        }
        return false;
    }

    @Override
    public String registerPlayer() throws RemoteException{
        String playerToken = TokenGenerator.generateToken(8);
        PlayerStats player_stats = new PlayerStats(playerToken, 0, 0, 0);
        playerStats.add(player_stats);
        System.out.println("Player registered: " + playerToken);
        return playerToken;
    }

    @Override
    public int numberOfPlayersInRoom(String roomToken) throws RemoteException {
        for (GameRoom room : gameRooms) {
            if (room.getRoomToken().equals(roomToken)) {
                return room.getPlayers().size();
            }
        }
        return 0;
    }

    @Override
    public boolean makeMove(String playerToken, String roomToken, int move) throws RemoteException {
        for (GameRoom room : gameRooms) {
            if (room.getRoomToken().equals(roomToken)) {
                return room.makeMove(playerToken, move);
            }
        }
        return false;
    }

    @Override
    public char[] getBoard(String room_token) throws RemoteException {
        for (GameRoom room : gameRooms) {
            if (room.getRoomToken().equals(room_token)) {
                return room.getBoard();
            }
        }
        return null;
    }

    @Override
    public boolean isGameOver(String room_token) throws RemoteException{
        for (GameRoom room : gameRooms) {
            if (room.getRoomToken().equals(room_token)) {
                return room.isGameOver();
            }
        }
        return true;
    }

    @Override
    public String getCurrentPlayer(String room_token) throws RemoteException{
        for (GameRoom room : gameRooms) {
            if (room.getRoomToken().equals(room_token)) {
                return room.getCurrentPlayer();
            }
        }
        return null;
    }
    @Override
    public void updateStats(String room_token) throws RemoteException{
        for (GameRoom room : gameRooms) {
            if (room.getRoomToken().equals(room_token) && room.isGameOver()) {
                for(PlayerStats player: playerStats){
                    if(player.getPlayerToken().equals(room.getWinner())){
                        player.setGames_played(player.getGamesPlayed()+1);
                        player.setGames_won(player.getGamesWon()+1);
                    }
                    if(player.getPlayerToken().equals(room.getLooser())){
                        player.setGames_played(player.getGamesPlayed()+1);
                        player.setGames_lost(player.getGamesLost()+1);
                    }
                    if(room.getDraw()!=null) {
                        String[] draw = room.getDraw();
                        if (player.getPlayerToken().equals(draw[0])) {
                            player.setGames_played(player.getGamesPlayed() + 1);
                        }
                        if (player.getPlayerToken().equals(draw[1])) {
                            player.setGames_played(player.getGamesPlayed() + 1);
                        }
                    }
                }
            }
        }
    }

    @Override
    public String showStats(String player) throws RemoteException{
        for (PlayerStats playerStats : playerStats) {
            if (playerStats.getPlayerToken().equals(player)) {
                return playerStats.toString();
            }
        }
        return "No stats found";
    }

    @Override
    public void deleteGameRoom(String roomToken) {
        Iterator<GameRoom> iterator = gameRooms.iterator();
        while (iterator.hasNext()) {
            GameRoom room = iterator.next();
            if (room.getRoomToken().equals(roomToken)) {
                iterator.remove();
                System.out.println("Room closed: " + roomToken);
            }
        }
    }

    @Override
    public boolean playerToOpenChat(String player, String room_token) throws RemoteException{
        for (GameRoom room : gameRooms) {
            if (room.getRoomToken().equals(room_token)) {
                if(Objects.equals(player, room.getPlayers().getFirst()))
                    return true;
            }
        }
        return false;
    }
}
