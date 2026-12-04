import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Calculator");
        System.out.println("Enter q as the operator to quit.");

        while (true) {
            System.out.print("Operator (+, -, *, /; q to quit): ");
            String operator = scanner.next();
            if (operator.equalsIgnoreCase("q")) {
                break;
            }

            System.out.print("First number: ");
            if (!scanner.hasNextDouble()) {
                System.out.println("Please enter a valid number.");
                scanner.next();
                continue;
            }
            double firstNumber = scanner.nextDouble();

            System.out.print("Second number: ");
            if (!scanner.hasNextDouble()) {
                System.out.println("Please enter a valid number.");
                scanner.next();
                continue;
            }
            double secondNumber = scanner.nextDouble();

            switch (operator) {
                case "+":
                    System.out.println("Result: " + (firstNumber + secondNumber));
                    break;
                case "-":
                    System.out.println("Result: " + (firstNumber - secondNumber));
                    break;
                case "*":
                    System.out.println("Result: " + (firstNumber * secondNumber));
                    break;
                case "/":
                    if (secondNumber == 0) {
                        System.out.println("Cannot divide by zero.");
                    } else {
                        System.out.println("Result: " + (firstNumber / secondNumber));
                    }
                    break;
                default:
                    System.out.println("Unknown operator. Use +, -, *, or /.");
            }
        }

        scanner.close();
        System.out.println("Calculator closed.");
    }
}

System.out.println("Running through GitHub CI/CD");