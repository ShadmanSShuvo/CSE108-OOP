import java.util.Scanner;

public class Client {

    public Client(String serverAddress, int serverPort) {
        Scanner scanner = null;
        try {
            System.out.print("Enter name of the client: ");
            scanner = new Scanner(System.in);
            String clientName = scanner.nextLine();
            SocketWrapper socketWrapper = new SocketWrapper(serverAddress, serverPort);
            socketWrapper.write(clientName);
            System.out.println("Enter Options: ");
            System.out.println("1: Registration");
            System.out.println("2: Login");
            System.out.println("3: Get List of connected users");
            System.out.println("4: Send to one");
            System.out.println("5: Broadcast");
            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    
                    break;
                case 2:
                    
                    break;
                case 3:
                    
                    break;
                case 4:
                    
                    break;
                case 5:
                    
                    break;
                default:
                    throw new AssertionError();
            }
            new ReadThreadClient(socketWrapper);
            new WriteThreadClient(socketWrapper, clientName);
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            scanner.close();
        }
    }

    public static void main(String args[]) {
        String serverAddress = "127.0.0.1";
        int serverPort = 44446;
        new Client(serverAddress, serverPort);
    }
}
