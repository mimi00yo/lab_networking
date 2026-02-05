// WAP that illustrate all the set and get method of the UDP Datagram Packet class.


import java.net.*;

public class DatagramPacketDemo10 {
    public static void main(String[] args) {
        try {
            // Create a byte array for data
            byte[] data = "Hello UDP".getBytes();

            // Create DatagramPacket for sending to localhost on port 9876
            DatagramPacket packet = new DatagramPacket(data, data.length, InetAddress.getByName("localhost"), 9876);

            // --- Using get methods ---
            System.out.println("Original Data: " + new String(packet.getData(), 0, packet.getLength()));
            System.out.println("Original Length: " + packet.getLength());
            System.out.println("Original Address: " + packet.getAddress());
            System.out.println("Original Port: " + packet.getPort());

            // --- Using set methods ---
            byte[] newData = "Updated Message".getBytes();
            packet.setData(newData);        // change data
            packet.setLength(newData.length); // change length
            packet.setPort(9999);           // change port
            packet.setAddress(InetAddress.getByName("127.0.0.1")); // change address

            // --- Check updated values ---
            System.out.println("\nAfter using set methods:");
            System.out.println("Updated Data: " + new String(packet.getData(), 0, packet.getLength()));
            System.out.println("Updated Length: " + packet.getLength());
            System.out.println("Updated Address: " + packet.getAddress());
            System.out.println("Updated Port: " + packet.getPort());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
