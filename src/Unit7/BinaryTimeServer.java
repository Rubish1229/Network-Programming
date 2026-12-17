package Unit7;

import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class BinaryTimeServer {
    public static void main(String[] args) {
        int port = 3738; // Demo port (standard Time protocol uses port 37)
        try (ServerSocket server = new ServerSocket(port)) {
            System.out.println("Binary server listening on port " + port);
            while (true) {
                try (Socket client = server.accept()) {
                    DataOutputStream out = new DataOutputStream(client.getOutputStream());
                    int secondsSinceEpoch = (int) (System.currentTimeMillis() / 1000L);
                    out.writeInt(secondsSinceEpoch); // Sends exact 4 big-endian bytes
                    out.flush();
                    System.out.println("Sent time: " + secondsSinceEpoch + " seconds since epoch to client.");
                } catch (IOException ex) {
                    System.err.println("Client error: " + ex.getMessage());
                }
            }
        } catch (IOException ex) {
            System.err.println("Server failed: " + ex.getMessage());
        }
    }
}
