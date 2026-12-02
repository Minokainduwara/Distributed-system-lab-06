package RMI_Calculator;
import java.rmi.*;

//Remote Interface for Calculator Operations 
public interface Calculator extends Remote {
    
    // Method that can be called remotely
    public int add(double a, double b) throws RemoteException;

    public int subtract(double a, double b) throws RemoteException;

    public int multiply(double a, double b) throws RemoteException;

    public int divide(double a, double b) throws RemoteException;

    
}
