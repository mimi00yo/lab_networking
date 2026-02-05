// WAP that downloads Webpage with URL Connection class


import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.FileWriter;

public class DownloadWebPage4 {
    public static void main(String[] args) {
        try {
            URI uri = URI.create("https://www.example.com");
            URL url = uri.toURL();

            URLConnection conn = url.openConnection();

            BufferedReader br = new BufferedReader(
                    new InputStreamReader(conn.getInputStream()));

            FileWriter fw = new FileWriter("webpage.html");

            String line;
            while ((line = br.readLine()) != null) {
                fw.write(line + "\n");
            }

            br.close();
            fw.close();

            System.out.println("Webpage downloaded successfully!");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
