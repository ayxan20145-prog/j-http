package com.jhttp;

import java.net.ServerSocket;
import java.net.Socket;

public class App {
    public static void main(String[] args) throws Exception {
        ServerSocket server = new ServerSocket(8080);

        System.out.println("Listening on http://localhost:8080");

        while (true) {
            Socket client = server.accept();

            System.out.println("connected");

            client.close();
        }
    }
}
