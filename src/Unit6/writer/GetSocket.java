package Unit6.writer;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;

public class GetSocket {
    static void main() {
        String urlhost="deerwalk.edu.np";
        int port=80;

        try(Socket socket=new Socket()){
            socket.connect(new InetSocketAddress(urlhost,port),5000);

            InetAddress remoteAddress=socket.getInetAddress();
            int remotePort=socket.getPort();
            InetAddress localAddress=socket.getLocalAddress();
            int localPort=socket.getLocalPort();

            System.out.println("Remote IP address : "+remoteAddress);
            System.out.println("Remote port : "+remotePort);
            System.out.println("Local IP address : "+localAddress);
            System.out.println("Local port : "+localPort);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
