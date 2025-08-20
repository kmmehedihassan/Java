package Week1_6;

import java.util.Scanner;

public class BooleanConditionals {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number to check if it's positive or negative ");

        int num = sc.nextInt();
        if(num>0){
            System.out.println("Positive");
        }
        else{
            System.out.println("Negative");
        }

        System.out.print("Enter a number to check if it's odd or even");
        if(num%2 == 0){
            System.out.println("Even");
        }
        else{
            System.out.println("Odd");
        }

        // int y = sc.nextInt();
        System.out.print("Enter the first number (a): ");
        int a = sc.nextInt();
        System.out.print("Enter the second number (b): ");
        int b = sc.nextInt();

        if(a>b){
            System.out.println("Larger number is: "+a);
        }
        else{
            System.out.println("Larger number is: "+b);
        }
        
        System.out.print("Enter a number to check if it's zero");
        int x = sc.nextInt();
        if (x==0){
            System.out.println("Zero");
        }else{
            System.err.println("Not Zero");
        }

    }
    
}
