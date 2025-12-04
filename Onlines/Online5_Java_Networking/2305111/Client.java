import java.io.*;
import static java.lang.System.exit;
import java.net.Socket;
import java.util.Scanner;
public class Client {
    private static ObjectOutputStream output;
    private static ObjectInputStream input;
    public static void main(String[] args) throws Exception
    {
        Socket socket = new Socket("localhost", 5000);
        output = new ObjectOutputStream(socket.getOutputStream());
        input = new ObjectInputStream(socket.getInputStream());
        Scanner scanner = new Scanner(System.in);
        new Thread(()->{
            try
            {
                while(true)
                {
                    Message msg = (Message) input.readObject();
                    System.out.println("[" + msg.getSender() + "]: " + msg.getContent()); 
                }
            }
            catch (Exception e)
            {
                System.out.println("Client here...");
            }
        }).start();
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        sendMessage(new Message(MessageType.JOIN, name, null, null));
        while (true) {
            System.out.println("\n1. AcquireList\n2. TransmitOne\n3. Broadcast\n4.Exit\nChoice: ");
            int choice = Integer.parseInt(scanner.nextLine());
            switch(choice) {
                case 1:
                sendMessage(new Message(MessageType.ACQUIRE_LIST, name, null, null));
                break;
                case 2:
                System.out.print("Recipient name: ");
                String recipient = scanner.nextLine();
                System.out.print("Message: ");
                String content = scanner.nextLine();
                sendMessage(new Message(MessageType.TRANSMIT_ONE, name, recipient, content));
                break;
                case 3:
                System.out.print("Broadcast message: ");
                String broadcast = scanner.nextLine();
                sendMessage(new Message(MessageType.BROADCAST, name, null, broadcast));
                break;
                case 4:
                exit(0);
                return;
            }
        }
    }
    private static void sendMessage(Message msg) throws IOException
    {
        output.writeObject(msg);
        output.flush();
    }
}
