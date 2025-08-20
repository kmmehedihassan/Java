package FileHandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class SplitAddMinusPow {
    public static void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(new FileReader("text.txt"));
            String line;
            while((line = br.readLine()) != null){
                String[] parts = line.split(" ");
                String command = parts[0];
                int num1 = Integer.parseInt(parts[1]);
                int num2 = Integer.parseInt(parts[2]);

                switch(command){
                    case "ADD":
                    System.out.println(num1 + " + " + num2 + "=" +(num1+num2));
                    break;

                    case "MINUS":
                    System.out.println(num1 + " - " + num2 + "=" +(num1-num2));
                    break;

                    case "POW":
                    System.out.println(num1 + " ^ " + num2 + "=" +Math.pow(num1,num2));
                    break;
                }
            }
            br.close();
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error processing file: "+e.getMessage());
        } 
    }
}
