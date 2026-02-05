import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class RMIClient12 {
    public static void main(String[] args) {
        try {
            // Connect to RMI registry on localhost
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);

            // Lookup remote object by name "Hello"
            Hello12 stub = (Hello12) registry.lookup("Hello");

            // Call remote method
            String response = stub.sayHello();
            System.out.println("Response from server: " + response);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
