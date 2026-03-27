package org.example.ticktacktoe.server;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Server {
    public static void main(String[] args) {
        try{
            GameImpl game = new GameImpl();
            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("TickTackToe", game);
            System.out.println("Server ready");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}