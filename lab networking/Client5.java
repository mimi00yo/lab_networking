/* WAP to create a simple client and server where the client sends a message to server 
and server reads that message */




import java.net.Socket;
import java.io.DataOutputStream;

public class Client5 {
    public static void main(String[] args) {
        try {
            // Connect to server (localhost, port 5000)
            Socket socket = new Socket("localhost", 5000);

            // Send message to server
            DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
            dos.writeUTF("Hello Server!");
            dos.flush();

            // Close resources
            dos.close();
            socket.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
