package OtherExceptions;

import java.util.Scanner;

public class UserArraySizeException {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("Enter Array Size: ");
            int size = scanner.nextInt();

            int[] array = new int[size];
            System.out.println("Array of size " + size + "created");
        } catch (NegativeArraySizeException e) {
            System.out.println("Caught negativeArraySizeException ");
        }finally{
            scanner.close();
        }
    }
}
