package com.jhttp;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.InputStream;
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

        String[] parts = requestLine.split(" ");
        String method = parts[0];
        String path = parts[1].equals("/") ? "/index.html" : parts[1];
        InputStream stream = method.equals("GET") && !path.contains("..") ? App.class.getResourceAsStream(path) : null;

        String response;
        byte[] content;

        if (stream != null) {
            try (InputStream variable = stream) {
                content = variable.readAllBytes();
            }
            String type = Files.probeContentType(Path.of(path));
            response = String.format("HTTP/1.1 200 OK\r\nContent-Type: %s\r\nContent-Length: %d\r\n\n", type, content.length);
        } else {
            try (InputStream notFound = App.class.getResourceAsStream("/404.html")) {
                content = notFound.readAllBytes();
            }
            response = String.format("HTTP/1.1 404 NOT FOUND\r\nContent-Length: %d\r\n", content.length);
        }

        out.write(response.getBytes());
        out.write(content);
        out.flush();
    }
}
