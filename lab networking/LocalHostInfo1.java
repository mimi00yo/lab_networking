// WAP that gets the localhost IP address, canonical name using InetAddress Methods.

import java.net.InetAddress;

public class LocalHostInfo1 {
    public static void main(String[] args) {
        try {
            // Get localhost address
            InetAddress localhost = InetAddress.getLocalHost();

            // Display details
            System.out.println("Host Name: " + localhost.getHostName());
            System.out.println("IP Address: " + localhost.getHostAddress());
            System.out.println("Canonical Host Name: " + localhost.getCanonicalHostName());

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
