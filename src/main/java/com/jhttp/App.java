package com.jhttp;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class App {
    public static void main(String[] args) throws Exception {
        ServerSocket server = new ServerSocket(8080);

        System.out.println("Listening on http://localhost:8080");

        while (true) {
            Socket client = server.accept();

            handleConnection(client);

            client.close();
        }
    }

    public static void handleConnection(Socket client) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(client.getInputStream()));

        String line;

        while ((line = reader.readLine()) != null && !line.isEmpty()) {
            System.out.println(line);
        }
    }
}
