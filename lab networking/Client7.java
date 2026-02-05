import java.io.*;
import java.net.*;

public class Client7 {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 5000);
            System.out.println("Connected to server.");

            // Streams for reading and writing
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            BufferedReader clientInput = new BufferedReader(new InputStreamReader(System.in));

            String serverMessage;
            while (true) {
                // Write to server
                System.out.print("Client: ");
                String message = clientInput.readLine();
                out.println(message);
                if (message.equalsIgnoreCase("exit")) {
                    System.out.println("Disconnected from server.");
                    break;
                }

                // Read from server
                serverMessage = in.readLine();
                System.out.println("Server: " + serverMessage);
            }

            socket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
