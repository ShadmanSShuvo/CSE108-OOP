import java.io.*;
import java.net.*;

public class FileServer {
    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(8889);
        System.out.println("File Server is running...");

        while (true) {
            Socket socket = serverSocket.accept();
            new FileHandler(socket).start();
        }
    }
}

class FileHandler extends Thread {
    private Socket socket;

    FileHandler(Socket socket) {
        this.socket = socket;
    }

    public void run() {
        try {
            InputStream in = socket.getInputStream();
            FileOutputStream fos = new FileOutputStream("received_file_" + System.currentTimeMillis() + ".txt");
            byte[] buffer = new byte[1024];
            int read;
            while ((read = in.read(buffer)) != -1) {
                fos.write(buffer, 0, read);
            }
            fos.close();
            socket.close();
            System.out.println("File received!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
