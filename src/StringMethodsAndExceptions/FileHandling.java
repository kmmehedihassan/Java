package StringMethodsAndExceptions;

import java.io.*;

public class FileHandling {
    public static void main(String[] args) {
        String filename = "example.txt";
        //File file =new file(C:\\)

        // Writing to a file
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) { //filewriter =example.txt
            writer.println("Hello, this is a test file.");
            writer.println("Java file handling is easy!");
            System.out.println("Data written to file successfully.");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }

        // Reading from a file
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            System.out.println("Reading from file:");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
