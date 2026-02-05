// WAP to create an RMI server and client

import java.rmi.Remote;
import java.rmi.RemoteException;

// Remote interface
public interface Hello12 extends Remote {
    String sayHello() throws RemoteException;
}
