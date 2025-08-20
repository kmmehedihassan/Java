package FileHandling;

import java.io.*;
import java.util.*;

public class ModifySpecificLine {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the line number you want to modify: ");
        int lineNumber = scanner.nextInt();
        scanner.nextLine(); 

        System.out.println("Enter the new text for the line: ");
        String newText = scanner.nextLine();

        List<String> lines = new ArrayList<>();
        String fileName = "output.txt";

        try {
            //Read the file from memory
            BufferedReader reader = new BufferedReader(new FileReader(fileName));
            String line;
            while((line = reader.readLine()) != null){
                lines.add(line);
            }
            reader.close();

            //Modify the specific Line
            if(lineNumber>0 && lineNumber <= lines.size()){
                lines.set(lineNumber - 1, newText);
            } else{
                System.out.println("Invalid line number! No changes made");
                scanner.close();
                return;
            }

            //Write the modified content back to the file
            PrintWriter writer = new PrintWriter(new FileWriter(fileName, false));
            for (String modifiedLines : lines){
                writer.println(modifiedLines);
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Error processing file : ");
        }
        scanner.close();
    }
}
