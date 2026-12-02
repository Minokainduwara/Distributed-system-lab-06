# Java RMI Hello World

This project demonstrates Java Remote Method Invocation (RMI), a Java API
for invoking methods on objects that run in another Java virtual machine.

## RMI concept

With RMI, a client calls an object method without knowing that the object is
on a remote server. RMI uses a remote interface to define the methods available
to clients, a server-side implementation for the method logic, and an RMI
registry for locating the registered object.

The normal flow is:

1. The remote interface extends `java.rmi.Remote`.
2. The implementation extends `UnicastRemoteObject` and implements the interface.
3. The server creates the implementation and registers it with the RMI registry.
4. The client looks up the registered object by name.
5. The client calls the remote method; RMI sends the request across the network
   and returns the result.

Remote method parameters and return values must be serializable. Every remote
method must declare or handle `RemoteException`, because network and registry
failures can occur.

## Project structure

The implementation is in the `RMI` package:

- [`RMI/HelloWorld.java`](RMI/HelloWorld.java) declares the remote
  `display()` interface.
- [`RMI/HelloImpl.java`](RMI/HelloImpl.java) implements `display()` and exports
  the object for remote access.
- [`RMI/HelloServer.java`](RMI/HelloServer.java) creates the implementation
  and binds it in the RMI registry as `HelloWorld`.
- [`RMI/HelloClient.java`](RMI/HelloClient.java) looks up `HelloWorld` and calls
  `display()`.

## How it works

`HelloWorld` is the remote interface:

```java
public interface HelloWorld extends Remote {
    public String display() throws RemoteException;
}
```

`HelloImpl` provides the implementation and returns:

```text
Hello, world! From RMI server.
```

The server registers the object at:

```text
rmi://localhost:1099/HelloWorld
```

The client performs the corresponding lookup and invokes `display()` remotely.
Although both processes run on the same machine in this example, RMI can also
work across networked machines by replacing `localhost` with the server's host
name or IP address.

## Running the project

Open a terminal in the project root (`lab5`) and compile all Java sources:

```bash
javac RMI/*.java
```

Start the RMI registry on port `1099`:

```bash
rmiregistry 1099
```

Keep this terminal open. In a second terminal, start the server from the project
root:

```bash
java RMI.HelloServer
```

You should see:

```text
HelloServer bound in registry
```

In a third terminal, run the client:

```bash
java RMI.HelloClient
```

The expected output is:

```text
Hello, world! From RMI server.
```

Stop the client and server with `Ctrl+C`. Stop `rmiregistry` in the registry
terminal in the same way.