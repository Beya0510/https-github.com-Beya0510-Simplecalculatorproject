package SimpleCalculator; // same package

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter first number:");
        double num1 = scanner.nextDouble();

        System.out.println("Enter operator (+, -, *, /, ^, sqrt, log):");
        String operator = scanner.next();

        double num2 = 0;
        if (!operator.equals("sqrt") && !operator.equals("log")) {
            System.out.println("Enter second number:");
            num2 = scanner.nextDouble();
        }

        switch (operator) {
            case "^":
                SimpleCalculator.power((long) num1, (long) num2);
                break;
            case "+":
                SimpleCalculator.sumTwoNumbers((long) num1, (long) num2);
                break;
            case "-":
                SimpleCalculator.subtractTwoNumbers((long) num1, (long) num2);
                break;
            case "/":
                SimpleCalculator.divideTwoNumbers((long) num1, (long) num2);
                break;
            case "*":
                SimpleCalculator.multiplyTwoNumbers((long) num1, (long) num2);
                break;
            case "sqrt":
                SimpleCalculator.squareRoot(num1);
                break;
            case "log":
                SimpleCalculator.log(num1);
                break;
            default:
                System.out.println("Unknown operator");
        }

        scanner.close();
    }
}
