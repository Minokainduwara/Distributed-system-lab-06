package RMI_Calculator;

import java.rmi.*;
// Server class for the Calculator application
public class CalculatorServer {
    public static void main(String[] args) {
        try {
            // Create an instance of the Calculator implementation
            CalculatorImpl obj = new CalculatorImpl();
            
            // Bind the remote object to the RMI registry
            Naming.rebind("rmi://localhost:1099/CalculatorService", obj);
            
            System.out.println("Calculator Server is running...");
        } catch (Exception e) {
            System.err.println("Server exception: " + e.toString());
            e.printStackTrace();
        }
    }
}
