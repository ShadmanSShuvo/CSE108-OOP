import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ConcurrentHashMap;

public class Server {
    private static final ConcurrentHashMap<String, ClientHandler>clients = new ConcurrentHashMap<>();
    public static void main(String[] args) throws IOException {
        try (ServerSocket serverSocket = new ServerSocket(5000))
        {
            System.out.println("Server started...");
            while (true)
            {
                Socket clientSocket = serverSocket.accept();
                ClientHandler handler = new ClientHandler(clientSocket, clients);
                handler.start();
            }
        }
    }
}

