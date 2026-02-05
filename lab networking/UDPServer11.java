// WAP that illustrate the socket client and socket server using the UDP Datagram Socket class.


import java.net.*;

public class UDPServer11 {
    public static void main(String[] args) {
        try {
            DatagramSocket serverSocket11 = new DatagramSocket(9876);
            byte[] receiveData = new byte[1024];
            byte[] sendData;

            System.out.println("UDP Server is running on port 9876...");

            while (true) {
                // Receive packet from client
                DatagramPacket receivePacket = new DatagramPacket(receiveData, receiveData.length);
                serverSocket11.receive(receivePacket);

                String message = new String(receivePacket.getData(), 0, receivePacket.getLength());
                System.out.println("Client says: " + message);

                // Send response to client
                String response = "Hello Client! I received: " + message;
                sendData = response.getBytes();

                InetAddress clientAddress = receivePacket.getAddress();
                int clientPort = receivePacket.getPort();

                DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length, clientAddress, clientPort);
                serverSocket11.send(sendPacket);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
