package Week1_2;

public class ReturnExample {
    public static void main(String[] args) {
        int sum = addNumbers(10, 20);
        System.out.println("Sum: " + sum);
    }

    // Method with a return value
    public static int addNumbers(int a, int b) {
        return a + b;
    }
}
