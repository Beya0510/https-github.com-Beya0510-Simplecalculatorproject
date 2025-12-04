package SimpleCalculator; // package declaration

public class SimpleCalculator {

    // subtraction
    public static void subtractTwoNumbers(long num1, long num2) {
        System.out.println(num1 - num2);
    }

    // addition
    public static void sumTwoNumbers(long num1, long num2) {
        System.out.println(num1 + num2);
    }

    // integer division
    public static void divideTwoNumbers(long num1, long num2) {
        if (num2 == 0) {
            System.out.println("Division by 0!");
            return;
        }
        System.out.println(num1 / num2);
    }

    // multiplication
    public static void multiplyTwoNumbers(long num1, long num2) {
        System.out.println(num1 * num2);
    }

    // power method
    public static void power(long n, long p) {
        long result = 1;
        long base = n;
        long exp = p;
        while (exp > 0) {
            if (exp % 2 != 0) {
                result *= base;
            }
            base *= base;
            exp /= 2;
        }
        System.out.println(result);
    }

    // square root
    public static void squareRoot(double n) {
        if (n < 0) {
            System.out.println("Cannot take square root of negative number!");
            return;
        }
        System.out.println(Math.sqrt(n));
    }

    // logarithm (base 10)
    public static void log(double n) {
        if (n <= 0) {
            System.out.println("Cannot take logarithm of non-positive number!");
            return;
        }
        System.out.println(Math.log10(n));
    }
}
