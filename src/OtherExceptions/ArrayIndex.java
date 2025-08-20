package OtherExceptions;

import java.util.Scanner;

public class ArrayIndex {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // ArrayList<Integer> numbers = new ArrayList<>();
        // numbers.add(input);

        System.out.println("Enter the size of Array :");
        int size = scanner.nextInt();
        int[] numbers = new int[size];

        System.out.println("Enter "+size + "numbers");
        for(int i = 0; i<size; i++){
            numbers[i] = scanner.nextInt();
        }
        try {
            System.out.println("Enter an index(0 to" +(size-1) +"): ");
            int index = scanner.nextInt();
            System.out.println("Value at index " + index + ": " +numbers[index]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught ArrayIndexOutofBoundsException : Index out of range");
        } finally{
            scanner.close();
        }
    }
}
