package RMI_Hello_World;

import java.rmi.*;

// Client lookup the remote object from the RMI registry and invokes the display() method,
public class HelloClient {

    public static void main(String[] args) {
        try {
            // Lookup the remote object registered by the server.
            HelloWorld remoteObj = (HelloWorld) Naming.lookup(
                    "rmi://localhost:1099/HelloWorld");

            // Invoke the remote method and display its response.
            System.out.println(remoteObj.display());

        } catch (Exception e) {
            System.out.println("HelloClient exception: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
