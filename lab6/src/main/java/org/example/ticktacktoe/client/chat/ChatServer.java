package org.example.ticktacktoe.client.chat;

import java.io.*;
import java.net.*;

public class ChatServer {
    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Usage: java ChatServer <port>");
            return;
        }
        int port = Integer.parseInt(args[0]);
        new ChatServer().openChat(port);
    }

    public void openChat(int port) {
        ServerSocket serverSocket = null;
        Socket clientSocket = null;

        try {
            serverSocket = new ServerSocket(port);
            clientSocket = serverSocket.accept();

            System.out.println("=====");
            System.out.println("CHAT");
            System.out.println("=====");
            System.out.println();

            BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);

            BufferedReader consoleInput = new BufferedReader(new InputStreamReader(System.in));

            new Thread(() -> {
                try {
                    String clientMessage;
                    while ((clientMessage = in.readLine()) != null) {
                        System.out.println("Opponent: " + clientMessage);
                    }
                } catch (IOException e) {
                    System.out.println("Connection error.");
                }
            }).start();

            while (!serverSocket.isClosed()) {
                String serverMessage;
                serverMessage = consoleInput.readLine();
                out.println(serverMessage);
            }

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (clientSocket != null && !clientSocket.isClosed()) {
                    clientSocket.close();
                }
                if (serverSocket != null && !serverSocket.isClosed()) {
                    serverSocket.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            System.out.println("Server socket closed.");
        }
    }
}
