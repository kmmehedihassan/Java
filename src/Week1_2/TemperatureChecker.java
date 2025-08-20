package Week1_2;

public class TemperatureChecker {
    public static void main(String[] args) {
        double celsius1 = 25.0;
        double celsius2 = 30.0;

        // Direct calculations in main()
        double fahrenheit1 = (celsius1 * (9.0 / 5.0)) + 32;
        double fahrenheit2 = (celsius2 * (9.0 / 5.0)) + 32;
        double average = (fahrenheit1 + fahrenheit2) / 2;

        System.out.println(celsius1 + "C converts to " + fahrenheit1 + "F");
        System.out.println(celsius2 + "C converts to " + fahrenheit2 + "F");
        System.out.println("Average temperature in Fahrenheit: " + average);
    }
}
