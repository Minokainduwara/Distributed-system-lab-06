package RMI_Calculator;

import java.rmi.*;
import java.rmi.server.UnicastRemoteObject;

public class CalculatorImpl extends UnicastRemoteObject implements Calculator{

    // Constructor - Export the Calculator object for remote access
    public CalculatorImpl() throws RemoteException {
        super();
    }

    // Perform addition on the server
    public double add(double a, double b) throws RemoteException {
        return a + b;
    }

    // Perform subtraction on the server
    public double subtract(double a, double b) throws RemoteException {
        return a - b;   
    }

    // Perform multiplication on the server
    public double multiply(double a, double b) throws RemoteException {
        return a * b;
    }

    // Perform division on the server
    public double divide(double a, double b) throws RemoteException {
        if (b == 0) {
            throw new ArithmeticException("Division by zero is not allowed.");
        }
        return a / b;
    }

}
    

