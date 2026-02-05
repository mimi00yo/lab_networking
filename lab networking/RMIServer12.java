

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class RMIServer12 {
    public static void main(String[] args) {
        try {
            // Create remote object
            HelloImpl12 obj = new HelloImpl12();

            // Start RMI registry on port 1099
            Registry registry = LocateRegistry.createRegistry(1099);

            // Bind object to name "Hello"
            registry.rebind("Hello", obj);

            System.out.println("RMI Server is running...");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
