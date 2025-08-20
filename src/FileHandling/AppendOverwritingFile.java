package FileHandling;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class AppendOverwritingFile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Do you want (O)verwrite or (A)ppend to the file? ");

        char choice = scanner.next().toUpperCase().charAt(0);
        scanner.nextLine();

        boolean append = (choice == 'A');
        try {
            PrintWriter writer = new PrintWriter(new FileWriter("example.txt",append));
            writer.println("Second New Line added to the file.");
            writer.close();
            System.out.println("File Updated Successfully");
        } catch (IOException e) {
            System.out.println("Error writing to the file: "+e.getMessage());
        }
        scanner.close();
    }
}
