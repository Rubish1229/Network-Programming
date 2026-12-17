package Unit7;

import java.io.*;
import java.net.*;

public class SimpleSocketServer {

    public static void main(String[] args) {

        try (ServerSocket server = new ServerSocket(5001)) {

            System.out.println("Server started on port 5001");

            try (Socket client = server.accept();

                 BufferedReader in = new BufferedReader(
                         new InputStreamReader(client.getInputStream()));

                 PrintWriter out = new PrintWriter(
                         client.getOutputStream(), true)) {

                String message;

                while ((message = in.readLine()) != null) {

                    System.out.println("Client: " + message);

                    if (message.equals("QUIT")) {
                        out.println("Goodbye!");
                        break;
                    }

                    out.println("Message received: " + message);
                }
            }

        } catch (IOException ex) {
            System.err.println("Server error: " + ex.getMessage());
        }
    }
}