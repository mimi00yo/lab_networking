/* WAP to create a simple client and server where the client sends a message to server 
and server reads that message */


import java.net.ServerSocket;
import java.net.Socket;
import java.io.DataInputStream;

public class Server5 {
    public static void main(String[] args) {
        try {
            // Create server socket on port 5000
            ServerSocket serverSocket = new ServerSocket(5000);
            System.out.println("Server started. Waiting for client...");

            // Accept client connection
            Socket socket = serverSocket.accept();
            System.out.println("Client connected.");

            // Read message from client
            DataInputStream dis = new DataInputStream(socket.getInputStream());
            String message = dis.readUTF();

            System.out.println("Message from client: " + message);

            // Close resources
            dis.close();
            socket.close();
            serverSocket.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
