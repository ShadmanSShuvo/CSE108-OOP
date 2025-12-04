import java.io.*;
import java.net.*;

class ClientHandler implements Runnable {
    Socket socket;
    BufferedReader in;
    PrintWriter out;
    String username;

    public ClientHandler(Socket socket) {
        this.socket = socket;
        try {
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);
            out.println("Enter your username:");
            username = in.readLine();
            Server.broadcast(username + " joined the chat", this);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void sendMessage(String msg) {
        out.println(msg);
    }

    @Override
    public void run() {
        String msg;
        try {
            while ((msg = in.readLine()) != null) {
                if (msg.equalsIgnoreCase("/users")) {
                    out.println(Server.getOnlineUsers());
                } else {
                    Server.broadcast(username + ": " + msg, this);
                }
            }
        } catch (IOException e) {
            System.out.println(username + " disconnected.");
        } finally {
            try {
                socket.close();
            } catch (IOException e) {
            }
            Server.removeClient(this);
            Server.broadcast(username + " left the chat", this);
        }
    }
}
