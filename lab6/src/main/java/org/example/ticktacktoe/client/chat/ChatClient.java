package org.example.ticktacktoe.client.chat;

import java.io.*;
import java.net.*;

public class ChatClient {
    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Usage: java ChatClient <port>");
            return;
        }
        int port = Integer.parseInt(args[0]);
        new ChatClient().joinChat(port);
    }

    public void joinChat(int port) {
        String serverAddress = "localhost";
        Socket socket = null;

        try {
            socket = new Socket(serverAddress, port);
            System.out.println("=====");
            System.out.println("CHAT");
            System.out.println("=====");
            System.out.println();

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            BufferedReader consoleInput = new BufferedReader(new InputStreamReader(System.in));

            new Thread(() -> {
                try {
                    String serverMessage;
                    while ((serverMessage = in.readLine()) != null) {
                        System.out.println("Opponent: " + serverMessage);
                    }
                } catch (IOException e) {
                    System.out.println("Connection error");
                }
            }).start();

            while (!socket.isClosed()) {
                String clientMessage;
                clientMessage = consoleInput.readLine();
                out.println(clientMessage);
            }

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (socket != null && !socket.isClosed()) {
                    socket.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            System.out.println("Client socket closed.");
        }
    }
}
