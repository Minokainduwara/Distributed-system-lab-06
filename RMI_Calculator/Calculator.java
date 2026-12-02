package RMI_Calculator;
import java.rmi.*;

//Remote Interface for Calculator Operations 
public interface Calculator extends Remote {
    
    // Method that can be called remotely
    public double add(double a, double b) throws RemoteException;

    public double subtract(double a, double b) throws RemoteException;

    public double multiply(double a, double b) throws RemoteException;

    public double divide(double a, double b) throws RemoteException;

    
}
