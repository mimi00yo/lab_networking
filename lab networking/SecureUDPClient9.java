// WAP to create a secure daytime UDP client and UDP server.

import javax.crypto.SecretKey;
import java.net.*;

public class SecureUDPClient9 {
    public static void main(String[] args) {
        try {
            DatagramSocket clientSocket = new DatagramSocket();
            InetAddress IPAddress = InetAddress.getByName("localhost");
            SecretKey key = CryptoHelper9.generateKey(); // Same key as server (for demo)

            String request = "Give me daytime";
            byte[] sendData = request.getBytes();

            DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length, IPAddress, 9876);
            clientSocket.send(sendPacket);

            byte[] receiveData = new byte[1024];
            DatagramPacket receivePacket = new DatagramPacket(receiveData, receiveData.length);
            clientSocket.receive(receivePacket);

            // Decrypt server message
            String daytime = CryptoHelper9.decrypt(receivePacket.getData(), key);
            System.out.println("Server daytime: " + daytime);

            clientSocket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
