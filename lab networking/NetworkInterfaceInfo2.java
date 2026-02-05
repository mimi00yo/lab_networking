/* WAP that lists out all the network interfaces and use the method of Network Interface Class to print
the characteristics of all interfaces.*/

import java.net.NetworkInterface;
import java.net.InetAddress;
import java.util.Enumeration;

public class NetworkInterfaceInfo2 {
    public static void main(String[] args) {
        try {
            Enumeration<NetworkInterface> interfaces =
                    NetworkInterface.getNetworkInterfaces();

            while (interfaces.hasMoreElements()) {
                NetworkInterface ni = interfaces.nextElement();

                System.out.println("Interface Name: " + ni.getName());
                System.out.println("Display Name: " + ni.getDisplayName());
                System.out.println("Is Up: " + ni.isUp());
                System.out.println("Is Loopback: " + ni.isLoopback());
                System.out.println("Is Virtual: " + ni.isVirtual());
                System.out.println("Supports Multicast: " + ni.supportsMulticast());

                Enumeration<InetAddress> addresses = ni.getInetAddresses();
                while (addresses.hasMoreElements()) {
                    InetAddress addr = addresses.nextElement();
                    System.out.println("IP Address: " + addr.getHostAddress());
                }

                System.out.println("-----------------------------------");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
