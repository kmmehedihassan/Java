package Week1Day8;

import java.util.Scanner;

public class SquareUserNumber {
    public static void main(String[] args) {
        int squaredValue = squareUser();
        System.out.println("The sqaure number enetered is " +squaredValue);
    }

    public static int squareUser() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please Enter a number :");
        String input = scanner.nextLine();
        int number = Integer.parseInt(input);
        return (int) Math.pow(number,2);
    }
}
