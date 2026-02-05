import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

// Implementation of remote interface
public class HelloImpl12 extends UnicastRemoteObject implements Hello12 {
    protected HelloImpl12() throws RemoteException {
        super();
    }

    @Override
    public String sayHello() throws RemoteException {
        return "Hello from RMI Server!";
    }
}
