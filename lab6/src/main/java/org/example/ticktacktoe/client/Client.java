package org.example.ticktacktoe.client;

import org.example.ticktacktoe.game.Game;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            Game stub = (Game) registry.lookup("TickTackToe");

            System.out.println("Welcome to TickTackToe!");
            String player_token = stub.registerPlayer();
            System.out.println("You are player: " + player_token);

            Scanner scanner = new Scanner(System.in);

            while (true){
                System.out.println(
                        "Press -> 0 to exit the program\n"
                        + "Press -> 1 to create the game room\n"
                        + "Press -> 2 to join game\n"
                        + "Press -> 3 to see availible game rooms\n"
                        + "Press -> 4 to show your statistics\n"
                );

                int decision = scanner.nextInt();

                switch (decision) {
                    case 0:
                        scanner.close();
                        System.exit(0);
                        break;
                    case 1:
                        stub.createRoom();
                        System.out.println("Room created successfully.");
                        break;
                    case 2:
                        int opening_chat = 0;
                        System.out.println("Provide room token: ");
                        String room_token = scanner.next();
                        if(!stub.joinRoom(player_token, room_token)){
                            System.out.println("Unable to join room");
                            break;
                        }
                        System.out.println("You have joined the room: " + room_token);

                        while(stub.numberOfPlayersInRoom(room_token) != 2) {
                            System.out.println("Waiting for other player... ");
                            Thread.sleep(1000);
                        }

                        boolean is_server = stub.playerToOpenChat(player_token, room_token);
                        if(is_server && opening_chat == 0){
                            openNewConsole("java -jar t-ChatServer.jar " + stub.getPort());
                            opening_chat++;
                        }
                        if(!is_server && opening_chat == 0){
                            Thread.sleep(1000);
                            openNewConsole("java -jar t-ChatClient.jar " + stub.getPort());
                            stub.setPort(stub.getPort() + 1);
                            opening_chat++;
                        }

                        System.out.println("=================");
                        System.out.println("Game has started!");
                        System.out.println("=================");

                        while(!stub.isGameOver(room_token)) {
                            clearScreen();
                            printBoard(stub.getBoard(room_token));

                            if(!Objects.equals(stub.getCurrentPlayer(room_token), player_token)) {
                                System.out.println("Waiting for opponent's move...");
                                Thread.sleep(1000);
                                if(stub.isGameOver(room_token)) {
                                    System.out.println("Game over!");
                                }
                                continue;
                            }

                            System.out.println("Select move [1-9]");
                            int move = scanner.nextInt();
                            if(!stub.makeMove(player_token, room_token, move))
                                System.out.println("Invalid move!");

                            if(stub.isGameOver(room_token)) {
                                printBoard(stub.getBoard(room_token));
                                System.out.println("Game over!");
                                stub.updateStats(room_token);
                            }
                        }
                        stub.deleteGameRoom(room_token);
                        break;
                    case 3:
                        if(stub.getAvailableRooms().isEmpty()){
                            System.out.println("There are no available rooms.");
                            break;
                        }
                        List<String> availableRooms = stub.getAvailableRooms();
                        System.out.println("Available rooms: ");
                        for (String room : availableRooms) {
                            System.out.println("Room: " + room + "  [" + stub.numberOfPlayersInRoom(room) + "/" + "2]");
                        }
                        break;
                    case 4:
                        System.out.println(stub.showStats(player_token));
                        break;
                    default:
                        System.out.println("Invalid command. Try again.");
                        break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    private static void printBoard(char[] board) {
        System.out.printf(
                "%c | %c | %c\n---------\n%c | %c | %c\n---------\n%c | %c | %c\n",
                board[0], board[1], board[2],
                board[3], board[4], board[5],
                board[6], board[7], board[8]
        );
    }

    private static void openNewConsole(String command){
        try {
            String os = System.getProperty("os.name").toLowerCase();
            ProcessBuilder processBuilder;

            if (os.contains("win")) {
                processBuilder = new ProcessBuilder("cmd.exe", "/c", "start", "cmd.exe", "/k", command);
            } else if (os.contains("mac")) {
                processBuilder = new ProcessBuilder("open", "-a", "Terminal.app", command);
            } else if (os.contains("nix") || os.contains("nux") || os.contains("aix")) {
                processBuilder = new ProcessBuilder("xterm", "-e", command);
            } else {
                throw new UnsupportedOperationException("Unknown operating system: " + os);
            }
            processBuilder.start();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
