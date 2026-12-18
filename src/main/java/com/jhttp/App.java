package com.jhttp;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Path;

public class App {
    public static void main(String[] args) throws Exception {
        try (ServerSocket server = new ServerSocket(8080)) {
            System.out.println("Listening on http://localhost:8080");

            while (true) {
                try (Socket client = server.accept()) {
                    handleConnection(client);
                }
            }
        }
    }

    public static void handleConnection(Socket client) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(client.getInputStream()));
        String requestLine = reader.readLine();

        OutputStream out = client.getOutputStream();

        String response;

        if (requestLine.equals("GET / HTTP/1.1")) {
            String status = "HTTP/1.1 200 OK";
            String content = new String(App.class.getResourceAsStream("/index.html").readAllBytes());
            int length = content.length();

            response = String.format("%s\r\nContent-length: %d\r\n\r\n%s", status, length, content);
        } else {
            String status = "HTTP/1.1 404 NOT FOUND";
            String content = new String(App.class.getResourceAsStream("/404.html").readAllBytes());
            int length = content.length();

            response = String.format("%s\r\nContent-length: %d\r\n\r\n%s", status, length, content);
        }

        out.write(response.getBytes());
        out.flush();
    }
}
