// // WAP to create a secure daytime UDP client and UDP server.


import javax.crypto.SecretKey;
import java.net.*;
import java.time.LocalDateTime;

public class SecureUDPServer9 {
    public static void main(String[] args) {
        try {
            DatagramSocket serverSocket9 = new DatagramSocket(9876);
            SecretKey key = CryptoHelper9.generateKey(); // AES key
            System.out.println("Server started on port 9876...");

            byte[] receiveData = new byte[1024];
            while (true) {
                DatagramPacket receivePacket = new DatagramPacket(receiveData, receiveData.length);
                serverSocket9.receive(receivePacket);

                String clientMsg = new String(receivePacket.getData(), 0, receivePacket.getLength());
                System.out.println("Received request: " + clientMsg);

                // Prepare encrypted daytime message
                String daytime = LocalDateTime.now().toString();
                byte[] encryptedData = CryptoHelper9.encrypt(daytime, key);

                DatagramPacket sendPacket = new DatagramPacket(
                        encryptedData, encryptedData.length,
                        receivePacket.getAddress(), receivePacket.getPort()
                );
                serverSocket9.send(sendPacket);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
