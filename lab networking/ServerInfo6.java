// WAP that show all the info of client socket using method.



import java.net.ServerSocket;
import java.net.Socket;

public class ServerInfo6 {
    public static void main(String[] args) {
        try {
            // Create server socket
            ServerSocket serverSocket = new ServerSocket(7000);
            System.out.println("Server waiting for client...");

            // Accept client connection
            Socket socket = serverSocket.accept();
            System.out.println("Client connected.\n");

            // Display client socket information
            System.out.println("Client IP Address : " + socket.getInetAddress());
            System.out.println("Client Host Name  : " + socket.getInetAddress().getHostName());
            System.out.println("Client Port       : " + socket.getPort());
            System.out.println("Local Port        : " + socket.getLocalPort());
            System.out.println("Local Address     : " + socket.getLocalAddress());
            System.out.println("Is Connected      : " + socket.isConnected());
            System.out.println("Is Closed         : " + socket.isClosed());

            socket.close();
            serverSocket.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
