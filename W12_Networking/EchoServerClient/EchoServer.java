import java.io.*;
import java.net.*;

public class EchoServer {
    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(9876);
        System.out.println("Server is running...");
        Socket socket = serverSocket.accept();

        BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter output = new PrintWriter(socket.getOutputStream(), true);

        String line;
        while (!(line = input.readLine()).equalsIgnoreCase("bye")) {
            output.println("Echo: " + line);
        }

        socket.close();
        serverSocket.close();
    }
}
