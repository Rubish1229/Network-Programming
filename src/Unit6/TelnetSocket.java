
package Unit6;

import java.io.*;
import java.net.Socket;

public class TelnetSocket {

    public static void main(String[] args) {

        try (Socket socket = new Socket("example.com", 80)) {

            // Send HTTP request to the server
            OutputStream outputStream = socket.getOutputStream();

            String request = "GET / HTTP/1.1\r\n" +
                    "Host: example.com\r\n" +
                    "Connection: close\r\n\r\n";

            outputStream.write(request.getBytes());
            outputStream.flush();

            // Read response from the server
            InputStream inputStream = socket.getInputStream();

            byte[] buffer = new byte[1024];
            int count;

            while ((count = inputStream.read(buffer)) != -1) {
                System.out.write(buffer, 0, count);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
