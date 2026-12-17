package Unit7;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.net.ServerSocket;
import java.net.Socket;

public class MultithreadedServer {
    public static void main(String[] args) throws IOException {
        try (ServerSocket server = new ServerSocket(13002)) {
            while (true) {
                Socket client = server.accept();
                new Thread(() -> handle(client)).start();   // new thread for each client
            }
        }
    }


    static void handle(Socket client) {
        try (client) {
            Writer out = new OutputStreamWriter(client.getOutputStream());
            out.write("Hello from thread " + Thread.currentThread().getName() + "\r\n");
            out.flush();
        } catch (IOException e) {
            System.err.println(e);
        }
    }
}
