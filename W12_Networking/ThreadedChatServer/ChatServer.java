import java.io.*;
import java.net.*;
import java.util.*;

public class ChatServer {
    private static final List<PrintWriter> clientWriters = Collections.synchronizedList(new ArrayList<>());

    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(9090);
        System.out.println("Chat server started...");

        while (true) {
            Socket socket = serverSocket.accept();
            ClientThread client = new ClientThread(socket);
            client.start();
        }
    }

    static class ClientThread extends Thread {
        private Socket socket;
        private PrintWriter out;

        ClientThread(Socket socket) {
            this.socket = socket;
        }

        public void run() {
            try {
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                out = new PrintWriter(socket.getOutputStream(), true);
                clientWriters.add(out);
                String message;
                while ((message = in.readLine()) != null) {
                    synchronized (clientWriters) {
                        for (PrintWriter writer : clientWriters) {
                            writer.println("Client says: " + message);
                        }
                    }
                }
            } catch (IOException e) {
                System.out.println("Connection error");
            } finally {
                clientWriters.remove(out);
                try {
                    socket.close();
                } catch (IOException e) {
                }
            }
        }
    }
}
