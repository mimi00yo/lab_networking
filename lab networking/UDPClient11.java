// WAP that illustrate the socket client and socket server using the UDP Datagram Socket class.


import java.net.*;
import java.util.Scanner;

public class UDPClient11 {
    public static void main(String[] args) {
        try {
            DatagramSocket clientSocket = new DatagramSocket();
            InetAddress serverAddress = InetAddress.getByName("localhost");
            byte[] sendData;
            byte[] receiveData = new byte[1024];

            Scanner sc = new Scanner(System.in);
            System.out.print("Enter a message to send to server: ");
            String message = sc.nextLine();

            sendData = message.getBytes();
            DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length, serverAddress, 9876);
            clientSocket.send(sendPacket);

            // Receive response from server
            DatagramPacket receivePacket = new DatagramPacket(receiveData, receiveData.length);
            clientSocket.receive(receivePacket);

            String serverResponse = new String(receivePacket.getData(), 0, receivePacket.getLength());
            System.out.println("Server says: " + serverResponse);

            clientSocket.close();
            sc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
