package Unit6;

import java.net.Socket;

//TestServer is the server running for it
public class PortScanner {
    static void main() {
        String host="127.0.0.1";
        int startPort=0;
        int endPort=8085;
        int timeout=200;

        System.out.println("Scanning ports on host: "+host+"from port "+startPort+" to "+endPort);


        for(int port=startPort;port<=endPort;port++) {
            try(Socket socket=new Socket()){
                socket.connect(new java.net.InetSocketAddress(host, port), timeout);

                System.out.println("Port " + port + " is OPEN");

            }
            catch (Exception e) {
                System.out.println("Port "+port+" is closed");
            }
        }

    }
}
