package org.example.ticktacktoe.game;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface Game extends Remote {
    int getPort() throws RemoteException;

    void setPort(int port) throws RemoteException;

    void createRoom() throws RemoteException;

    List<String> getAvailableRooms() throws RemoteException;

    boolean joinRoom(String playerToken, String roomToken) throws RemoteException;

    String registerPlayer() throws RemoteException;

    int numberOfPlayersInRoom(String roomToken) throws RemoteException;

    boolean makeMove(String playerToken, String roomToken, int move) throws RemoteException;

    char[] getBoard(String room_token) throws RemoteException;

    boolean isGameOver(String room_token) throws RemoteException;

    String getCurrentPlayer(String room_token) throws RemoteException;

    void updateStats(String room_token) throws RemoteException;

    String showStats(String player) throws RemoteException;

    void deleteGameRoom(String room_token) throws RemoteException;

    boolean playerToOpenChat(String player, String room_token) throws RemoteException;
}
