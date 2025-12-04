import java.io.*;
import java.net.*;
import java.util.*;

public class Server {
    static Set<ClientHandler> clientHandlers = new HashSet<>();

    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(1234);
        System.out.println("Server started on port 1234...");

        while (true) {
            Socket socket = serverSocket.accept();
            System.out.println("New client connected...");
            ClientHandler clientHandler = new ClientHandler(socket);
            clientHandlers.add(clientHandler);
            new Thread(clientHandler).start();
        }
    }

    static void broadcast(String msg, ClientHandler sender) {
        for (ClientHandler client : clientHandlers) {
            if (client != sender) {
                client.sendMessage(msg);
            }
        }
    }

    static void removeClient(ClientHandler clientHandler) {
        clientHandlers.remove(clientHandler);
    }

    static String getOnlineUsers() {
        StringBuilder sb = new StringBuilder("Online Users:\n");
        for (ClientHandler client : clientHandlers) {
            sb.append("- ").append(client.username).append("\n");
        }
        return sb.toString();
    }
}
