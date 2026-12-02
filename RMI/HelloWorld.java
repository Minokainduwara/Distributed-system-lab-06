package RMI;
import java.rmi.*;

public interface HelloWorld extends Remote {
    
    // Method that can be called remotely
    public String sayhello() throws RemoteException;
}
