package Unit7;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
public class SimpleSocketWriter {
    public static void main(String[] args) {
        try (Socket socket = new Socket("127.0.0.1", 5001);
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
            out.println("Hello Server");
            System.out.println("Server replied: " + in.readLine());
            out.println("QUIT");
            System.out.println("Server replied: " + in.readLine());
        } catch (IOException ex) {
            System.err.println("Client I/O error: " + ex.getMessage());
        }
    }
}
