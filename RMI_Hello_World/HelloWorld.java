package RMI_Hello_World;
import java.rmi.*;

public interface HelloWorld extends Remote {
    
    // Method that can be called remotely
    public String display() throws RemoteException;
}
