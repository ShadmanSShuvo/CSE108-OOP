import java.net.*;

public class LocalHostInfo {
    public static void main(String[] args) throws UnknownHostException {
        InetAddress localHost = InetAddress.getLocalHost();
        System.out.println("Hostname: " + localHost.getHostName());
        System.out.println("IP Address: " + localHost.getHostAddress());
    }
}
