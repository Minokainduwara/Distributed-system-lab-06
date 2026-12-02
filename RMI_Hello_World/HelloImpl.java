package RMI_Hello_World;

import java.rmi.*;
import java.rmi.server.UnicastRemoteObject;

//Implementation of remote
public class HelloImpl extends UnicastRemoteObject implements HelloWorld{

    // Constructor export this object from remote access
    public HelloImpl() throws RemoteException {
        super();
    }

    // Implementation of the remote method
    public String display() throws RemoteException {
        return "Hello, world! From RMI server.";   
    }
    
}
