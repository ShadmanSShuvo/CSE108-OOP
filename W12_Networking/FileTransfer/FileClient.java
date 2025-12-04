import java.io.*;
import java.net.*;

public class FileClient {
    public static void main(String[] args) throws IOException {
        Socket socket = new Socket("localhost", 8889);
        File file = new File("sample.txt"); // Change to your file path
        FileInputStream fis = new FileInputStream(file);
        OutputStream out = socket.getOutputStream();

        byte[] buffer = new byte[1024];
        int read;
        while ((read = fis.read(buffer)) != -1) {
            out.write(buffer, 0, read);
        }
        fis.close();
        out.close();
        socket.close();
        System.out.println("File sent to server!");
    }
} 
