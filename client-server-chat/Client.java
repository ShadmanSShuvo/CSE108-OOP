import java.io.*;
import java.net.*;
import java.util.function.Consumer;

public class Client {
    private String serverIP;
    private int serverPort;
    private Socket socket;
    private PrintWriter out;
    private BufferedReader in;
    private Thread receiveThread;
    private Consumer<String> messageReceiver;
    private ClientApp app;

    public Client(String ip, int port, ClientApp app) {
        this.serverIP = ip;
        this.serverPort = port;
        this.app = app;
    }

    public void connect() {
        try {
            socket = new Socket(serverIP, serverPort);
            out = new PrintWriter(socket.getOutputStream(), true);
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            app.showChatScene();

            receiveThread = new Thread(() -> {
                String line;
                try {
                    while ((line = in.readLine()) != null) {
                        if (messageReceiver != null) {
                            messageReceiver.accept(line);
                        }
                    }
                } catch (IOException e) {
                    System.out.println("Connection closed.");
                }
            });
            receiveThread.setDaemon(true);
            receiveThread.start();

        } catch (IOException e) {
            System.out.println("Connection failed: " + e.getMessage());
        }
    }

    public void sendMessage(String msg) {
        if (out != null) {
            out.println(msg);
        }
    }

    public void setMessageReceiver(Consumer<String> receiver) {
        this.messageReceiver = receiver;
    }
}
