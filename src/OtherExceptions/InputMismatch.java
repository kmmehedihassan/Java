package OtherExceptions;

import java.util.InputMismatchException;
import java.util.Scanner;

public class InputMismatch {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        try {
            System.out.println("Enter an integer : ");
            int userInput = scanner.nextInt();
            System.out.println("You Entered: "+ userInput);
        } catch (InputMismatchException e) {
            System.out.println("Caught InputMismatchException ");
        } finally {
            scanner.close();
        }
    }
}
