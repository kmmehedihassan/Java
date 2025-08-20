package Week1_5;

import java.util.Scanner;

public class Scan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number between 0 to 99: ");
        int userInput = sc.nextInt();

        System.out.println("You entered " +userInput);

        System.out.print("Enter a decimal between 0 - 1: ");
        double userDouble = sc.nextDouble();

        System.out.println("You entered "+userDouble);

        int intValue = (int)userDouble;
        System.out.println("Your converted number is "+intValue);

        sc.nextLine();

        System.out.print("Enter another number between 0 - 99(as text): ");
        String userString = sc.nextLine();
        int convertedInt = Integer.parseInt(userString);
        System.out.println("Converted Integer from string "+convertedInt);

    }
    
}
