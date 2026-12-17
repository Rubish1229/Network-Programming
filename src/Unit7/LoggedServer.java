package Unit7;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class LoggedServer {

    private static final Logger ACCESS_LOG =
            Logger.getLogger("com.example.server.access");

    private static final Logger ERROR_LOG =
            Logger.getLogger("com.example.server.error");

    public static void main(String[] args) {

        // Configure log files
        try {
            FileHandler accessHandler =
                    new FileHandler("server-access.%g.log", 1048576, 3, true);

            FileHandler errHandler =
                    new FileHandler("server-errors.%g.log", 1048576, 3, true);

            accessHandler.setFormatter(new SimpleFormatter());
            errHandler.setFormatter(new SimpleFormatter());

            ACCESS_LOG.addHandler(accessHandler);
            ERROR_LOG.addHandler(errHandler);

            ACCESS_LOG.setUseParentHandlers(true);
            ERROR_LOG.setUseParentHandlers(true);

        } catch (IOException ex) {
            System.err.println("Failed to initialize logger: " + ex.getMessage());
        }

        // Start server
        try (ServerSocket server = new ServerSocket(5002)) {

            ACCESS_LOG.info("Server started on port 5000");

            while (true) {

                try (Socket client = server.accept()) {

                    ACCESS_LOG.info(
                            "Client connected: " + client.getInetAddress()
                    );

                } catch (IOException ex) {

                    ERROR_LOG.log(Level.SEVERE,
                            "Client connection error", ex);
                }
            }

        } catch (IOException ex) {

            ERROR_LOG.log(Level.SEVERE,
                    "Server failed", ex);
        }
    }
}