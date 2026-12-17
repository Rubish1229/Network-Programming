package Unit6;

import java.net.ServerSocket;

public class TestServer {
    public static void main(String[] args) throws Exception {

        ServerSocket server = new ServerSocket(8080);

        System.out.println("Server started on port 8080");

        server.accept();
    }
}