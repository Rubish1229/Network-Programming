package Unit6.writer;

import java.io.IOException;
import java.net.Socket;

public class SocketOptionsExample {
    public static void main(String[] args) {
        String urlhost="tupapers.com";;
        int port=80;

        try(Socket socket=new Socket()) {
            //set options before connecting where possible
            socket.setReuseAddress(true);
            socket.setReceiveBufferSize(16*1024);
            socket.setSendBufferSize(16*1024);
            socket.setTrafficClass(0x10);


            //connect with a 5 second conncation timeout
            socket.connect(new java.net.InetSocketAddress(urlhost,port),5000);

            //set or update options after connecting
            socket.setTcpNoDelay(true);
            socket.setSoTimeout(5000);
            socket.setKeepAlive(true);
            socket.setOOBInline(true);
            socket.setSoLinger(true,5);

            System.out.println("Connectd to : "+socket.getRemoteSocketAddress());
            System.out.println("TCP No Delay: "+socket.getTcpNoDelay());
            System.out.println("Receive Buffer Size: "+socket.getReceiveBufferSize()+"bytes");
            System.out.println("Send Buffer Size: "+socket.getSendBufferSize()+"bytes");
            System.out.println("So Timeout: "+socket.getSoTimeout()+"ms");
            System.out.println("Keep Alive: "+socket.getKeepAlive());
            System.out.println("OOB Inline: "+socket.getOOBInline());
            System.out.println("So Linger enabled: "+(socket.getSoLinger()>=0));
            System.out.println("So Linger seconds: "+(socket.getSoLinger()));
            System.out.println("IP_TOS traffic class: "+socket.getTrafficClass());
            System.out.println("SO_REUSEADDR: "+socket.getReuseAddress());



        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
