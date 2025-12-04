
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ReadThreadServer implements Runnable {

    private Thread thr;
    private SocketWrapper socketWrapper;
    public HashMap<String, SocketWrapper> clientMap;
    public HashMap<String, String> UsersMap;
    public List UsrList = new ArrayList<String>();

    public ReadThreadServer(HashMap<String, SocketWrapper> map, SocketWrapper socketWrapper) {
        this.clientMap = map;
        this.socketWrapper = socketWrapper;
        this.thr = new Thread(this);
        thr.start();
    }

    public void run() {
        try {
            while (true) {
                Object o = socketWrapper.read();
                if (o instanceof Message) {
                    Message obj = (Message) o;
                    String to = obj.getTo();
                    SocketWrapper nu = (SocketWrapper) clientMap.get(to);
                    if (nu != null) {
                        nu.write(obj);
                    }
                }
                if (o instanceof Registration) {
                    Registration obj = (Registration) o;
                    String username = obj.getUsername();
                    String password = obj.getpassword();
                    UsersMap.put(username, password);

                }
                if (o instanceof Login) {
                    Login obj = (Login) o;
                    String username = obj.getUsername();
                    String password = obj.getpassword();
                    UsrList.add(username);
                    String toCheck = UsersMap.get(username);
                    if (toCheck == password) {
                        System.out.println("Login Successful");
                    }

                }

                if (o instanceof BroadMessage) {
                    BroadMessage obj = (BroadMessage) o;

                    
                    for (int i=0; i<clientMap.size(); i++) {
                
                        SocketWrapper nu = (SocketWrapper) clientMap.get(UsrList.get(i));
                        if (nu != null) {
                            nu.write(obj);
                        }
                    }
                }
            }
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            try {
                socketWrapper.closeConnection();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
