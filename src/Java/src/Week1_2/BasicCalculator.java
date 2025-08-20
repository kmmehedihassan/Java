package Week1_2;

public class BasicCalculator {
    public static void main(String[] args) {
        int firstNumber = 8;
        int secondNumber = 17;

        // Perform operations
        int sum = add(firstNumber, secondNumber);
        int difference = subtract(firstNumber, secondNumber);
        int product = multiply(firstNumber, secondNumber);
        double quotient = divide(firstNumber, secondNumber);

        // Print results
        printResult(firstNumber, secondNumber, sum, "+");
        printResult(firstNumber, secondNumber, difference, "-");
        printResult(firstNumber, secondNumber, product, "*");
        System.out.println(firstNumber + " / " + secondNumber + " = " + quotient);
    }

    // Addition
    public static int add(int a, int b) {
        return a + b;
    }

    // Subtraction
    public static int subtract(int a, int b) {
        return a - b;
    }

    // Multiplication
    public static int multiply(int a, int b) {
        return a * b;
    }

    // Division
    public static double divide(int a, int b) {
        if (b != 0) {
            return (double) a / b; // Cast to double for accurate division
        } else {
            System.out.println("Division by zero is not allowed!");
            return 0.0;
        }
    }

    // Print result
    public static void printResult(int a, int b, int result, String operator) {
        System.out.println(a + " " + operator + " " + b + " = " + result);
    }
}
