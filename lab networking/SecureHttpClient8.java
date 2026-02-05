import javax.net.ssl.*;
import java.io.*;
import java.security.cert.X509Certificate;

public class SecureHttpClient8 {
    public static void main(String[] args) {
        String host = "www.example.com";
        int port = 443; // HTTPS port

        try {
            // Create SSL socket
            SSLSocketFactory factory = (SSLSocketFactory) SSLSocketFactory.getDefault();
            SSLSocket socket = (SSLSocket) factory.createSocket(host, port);

            // Start handshake (SSL/TLS negotiation)
            socket.startHandshake();

            // Streams for reading and writing
            PrintWriter out = new PrintWriter(new OutputStreamWriter(socket.getOutputStream()));
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            // Send HTTP GET request
            out.println("GET / HTTP/1.1");
            out.println("Host: " + host);
            out.println("Connection: close");
            out.println(); // empty line signals end of headers
            out.flush();

            // Read and print response from server
            String line;
            while ((line = in.readLine()) != null) {
                System.out.println(line);
            }

            // Close streams and socket
            in.close();
            out.close();
            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
