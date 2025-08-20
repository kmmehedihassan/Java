package StringMethodsAndExceptions;

public class ExceptionHandling {
    public static void main(String[] args) {
        try {
            int result = 10 / 0; // This will throw ArithmeticException
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero! " + e.getMessage());
        }

        // Handling array index out of bounds
        try {
            int[] arr = new int[5];
            arr[10] = 42; // This will throw ArrayIndexOutOfBoundsException
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Array index out of bounds! " + e);
        }

        // Handling NumberFormatException
        try {
            int num = Integer.parseInt("NotANumber"); // This will throw NumberFormatException
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid number format! " + e.getMessage());
        }
    }
}

