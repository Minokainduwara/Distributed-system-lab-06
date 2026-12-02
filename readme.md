# Java RMI Examples

This lab contains two Java Remote Method Invocation (RMI) applications:

- [RMI Hello World](RMI_Hello_World/) demonstrates a basic remote method call.
- [RMI Calculator](RMI_Calculator/) demonstrates remote arithmetic operations
  with interactive client input.

## What is RMI?

Java RMI allows a Java program to invoke methods on an object that runs in
another Java Virtual Machine (JVM). The method call looks similar to a regular
Java method call, while RMI handles communication, serialization, and network
errors behind the scenes.

An RMI application normally contains:

1. A remote interface that extends `java.rmi.Remote`.
2. An implementation class that extends `UnicastRemoteObject`.
3. A server that creates the implementation and registers it in the RMI
   registry.
4. A client that looks up the registered object and invokes its remote methods.

Remote methods must declare `throws RemoteException` because registry, network,
and server communication may fail.

The RMI registry is a simple lookup service:

```text
Client lookup by name -> RMI registry -> Remote object -> Server method
```

## Project structure

```text
lab5/
├── RMI_Hello_World/
│   ├── HelloWorld.java
│   ├── HelloImpl.java
│   ├── HelloServer.java
│   └── HelloClient.java
├── RMI_Calculator/
│   ├── Calculator.java
│   ├── CalculatorImpl.java
│   ├── CalculatorServer.java
│   └── CalculatorClient.java
├── .gitignore
└── readme.md
```

Compiled `.class` files may also appear in these project directories. They are
ignored by [.gitignore](.gitignore).

## 1. RMI Hello World

The Hello World project demonstrates the basic RMI request and response flow.

| File | Purpose |
| --- | --- |
| [HelloWorld.java](RMI_Hello_World/HelloWorld.java) | Declares the remote `display()` method |
| [HelloImpl.java](RMI_Hello_World/HelloImpl.java) | Implements `display()` and exports the remote object |
| [HelloServer.java](RMI_Hello_World/HelloServer.java) | Registers the object as `HelloWorld` |
| [HelloClient.java](RMI_Hello_World/HelloClient.java) | Looks up the object and calls `display()` |

The remote interface is:

```java
public interface HelloWorld extends Remote {
    public String display() throws RemoteException;
}
```

The server registers the object at:

```text
rmi://localhost:1099/HelloWorld
```

The client receives:

```text
Hello, world! From RMI server.
```

### Compile

From the project root:

```bash
javac RMI_Hello_World/*.java
```

### Run

In the first terminal, start the RMI registry:

```bash
rmiregistry 1099
```

If port `1099` is already in use, stop the existing registry before starting
another instance.

In a second terminal, start the server:

```bash
java RMI_Hello_World.HelloServer
```

Expected output:

```text
HelloServer bound in registry
```

In a third terminal, run the client:

```bash
java RMI_Hello_World.HelloClient
```

The client prints the server response shown above.

## 2. RMI Calculator

The Calculator project demonstrates remote method arguments and arithmetic
results. The client accepts two numbers and sends the selected operation to the
server.

| File | Purpose |
| --- | --- |
| [Calculator.java](RMI_Calculator/Calculator.java) | Declares add, subtract, multiply, and divide methods |
| [CalculatorImpl.java](RMI_Calculator/CalculatorImpl.java) | Implements the arithmetic operations |
| [CalculatorServer.java](RMI_Calculator/CalculatorServer.java) | Registers the service as `CalculatorService` |
| [CalculatorClient.java](RMI_Calculator/CalculatorClient.java) | Reads input and invokes the selected operation |

The service is registered at:

```text
rmi://localhost:1099/CalculatorService
```

The implementation provides:

- `add(a, b)`
- `subtract(a, b)`
- `multiply(a, b)`
- `divide(a, b)`

Division by zero throws an `ArithmeticException`.

### Compile

From the project root:

```bash
javac RMI_Calculator/*.java
```

### Run

Use one terminal for the RMI registry:

```bash
rmiregistry 1099
```

Use a second terminal for the Calculator server:

```bash
java RMI_Calculator.CalculatorServer
```

Expected output:

```text
Calculator Server is running...
```

Use a third terminal for the client:

```bash
java RMI_Calculator.CalculatorClient
```

The client asks for two numbers and an operation:

```text
Enter first number:
Enter second number:

Select operation:
1. Add
2. Subtract
3. Multiply
4. Divide
Enter choice (1-4):
```

It then prints the result returned from the remote server:

```text
Result: <calculated-value>
```

## Running both examples

Only one RMI registry is needed because both services can use port `1099`.
Start the registry once, then start the required server and client in separate
terminals. Each server registers a different name:

- `HelloWorld`
- `CalculatorService`
