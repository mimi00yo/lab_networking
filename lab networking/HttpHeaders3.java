// WAP that prints all arbitrary HTTP headers.

import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import java.util.List;

public class HttpHeaders3 {
    public static void main(String[] args) {
        try {
            URI uri = URI.create("https://www.google.com");
            URL url = uri.toURL();

            URLConnection conn = url.openConnection();
            conn.connect();

            Map<String, List<String>> headers = conn.getHeaderFields();

            for (Map.Entry<String, List<String>> entry : headers.entrySet()) {
                System.out.println(entry.getKey() + " : " + entry.getValue());
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

