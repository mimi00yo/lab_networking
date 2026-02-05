// WAP that show all the info of client socket using method.


import java.net.Socket;

public class ClientInfo6{
    public static void main(String[] args) {
        try {
            // Connect to server
            Socket socket = new Socket("127.0.0.1", 7000);
            System.out.println("Connected to server.");

            socket.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
