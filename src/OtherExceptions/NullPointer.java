package OtherExceptions;

import java.util.Scanner;

public class NullPointer {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("Enter a word: ");
            String text = scanner.nextLine();

            if(text.equals("null")){
                text = null;
            }
            
            System.out.println("Text length: " +text.length());

        } catch (NullPointerException e) {
            System.out.println("Caught NullPointerException: The string is null");
        } finally {
            scanner.close();
        }
    }
}
