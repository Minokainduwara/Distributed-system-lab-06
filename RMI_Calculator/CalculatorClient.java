package RMI_Calculator;

import java.rmi.*;
import java.util.Scanner;

// Calculaor Client to interact with the remote Calculator service
public class CalculatorClient {
    public static void main(String[] args) {
        try {
            Calculator calculator = (Calculator) Naming.lookup("rmi://localhost:1099/CalculatorService");
            Scanner sc = new Scanner(System.in);

            // Read the two numbers from the user
            System.out.print("Enter first number: ");
            double num1 = sc.nextDouble();

            System.out.print("Enter second number: ");
            double num2 = sc.nextDouble();

            // Display the available operations
            System.out.println("\nSelect operation: ");
            System.out.println("1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Multiply");
            System.out.println("4. Divide");

            System.out.print("Enter choice (1-4): ");
            int choice = sc.nextInt();  
            double result;
            
            // Call the selected remote method on the server
            switch (choice) {
                case 1:
                    result = calculator.add(num1, num2);
                    break;
                case 2:
                    result = calculator.subtract(num1, num2);
                    break;
                case 3:
                    result = calculator.multiply(num1, num2);
                    break;
                case 4:
                    result = calculator.divide(num1, num2);
                    break;
                default:
                    System.out.println("Invalid choice");
                    return;
            }

            // Display the result returned by the server
            System.out.println("Result: " + result);
            
        } catch (ArithmeticException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
