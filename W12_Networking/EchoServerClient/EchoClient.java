import java.io.*;
import java.net.*;

public class EchoClient {
    public static void main(String[] args) throws IOException {
        Socket socket = new Socket("localhost", 9876);
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter output = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader response = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        String line;
        while (!(line = input.readLine()).equalsIgnoreCase("bye")) {
            output.println(line);
            System.out.println("Server: " + response.readLine());
        }

        socket.close();
    }
}
