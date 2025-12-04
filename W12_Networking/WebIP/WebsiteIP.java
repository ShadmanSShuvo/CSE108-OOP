import java.net.*;

public class WebsiteIP {
    public static void main(String[] args) {
        try {
            InetAddress address = InetAddress.getByName("www.google.com");
            System.out.println("IP address: " + address.getHostAddress());
        } catch (UnknownHostException e) {
            System.out.println("Unable to resolve host");
        }
    }
}
