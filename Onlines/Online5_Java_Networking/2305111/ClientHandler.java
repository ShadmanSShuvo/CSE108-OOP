import java.io.*;
import java.net.Socket;
import java.util.Map;

public class ClientHandler extends Thread
{
    private Socket socket;
    private String clientName;
    private ObjectInputStream input;
    private ObjectOutputStream output;
    private final Map<String, ClientHandler> clients;

    public ClientHandler(Socket socket, Map<String, ClientHandler> clients) throws IOException
    {
        this.socket = socket;
        this.clients = clients;
        this.input = new ObjectInputStream(socket.getInputStream());
        this.output = new ObjectOutputStream(socket.getOutputStream());
    }
    @Override
    public void run()
    {
        try
        {
            while(true)
            {
                Message msg =(Message) input.readObject();
                switch(msg.getType())
                {
                    case JOIN:
                    clientName = msg.getSender();
                    clients.put(clientName, this);
                    break;
                    case ACQUIRE_LIST:
                    StringBuilder sb = new StringBuilder();
                    for(String name : clients.keySet()) sb.append(name).append("\n");
                    sendMessage(new Message(MessageType.LIST, "Server", clientName, sb.toString()));
                    break;
                    case TRANSMIT_ONE:
                    ClientHandler receiver = clients.get(msg.getRecipient());
                    if(receiver != null) receiver.sendMessage(new Message(MessageType.MESSAGE, msg.getSender(), msg.getRecipient(), msg.getContent()));
                    break;
                    case BROADCAST:
                    for(Map.Entry<String, ClientHandler> entry : clients.entrySet()) if(!entry.getKey().equals(clientName)) entry.getValue().sendMessage(new Message(MessageType.MESSAGE, clientName, entry.getKey(), msg.getContent()));
                    break;
                }
            }
        }
        catch(Exception e)
        {
            System.out.println("Client named " + clientName + " disconnected");
            clients.remove(clientName);
        }
    }
    public void sendMessage(Message msg) throws IOException
    {
        output.writeObject(msg);
        output.flush();
    }
}

