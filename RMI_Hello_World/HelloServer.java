package RMI_Hello_World;

import java.rmi.*;

// Server class to bind the remote object
public class HelloServer {

    public static void main(String[] args) {
        try {
            // Create an instance of the remote object
            HelloImpl obj = new HelloImpl();

            // Register the remote object with the RMI registry
            Naming.rebind(
                    "rmi://localhost:1099/HelloWorld",
                    obj);

            System.out.println("HelloServer bound in registry");
        } catch (Exception e) {
            System.out.println("HelloServer error: " + e.getMessage());
            e.printStackTrace();
        }
    }

}
