package Week1_2;

public class TemperatureCheckerMethod {
    public static void main(String[] args) {
        double celsius1 = 25.0;
        double celsius2 = 30.0;

        double fahrenheit1 = convertToFahrenheit(celsius1);
        double fahrenheit2 = convertToFahrenheit(celsius2);
        double average = calculateAverage(fahrenheit1, fahrenheit2);

        printConversion(celsius1, fahrenheit1);
        printConversion(celsius2, fahrenheit2);
        System.out.println("Average temperature in Fahrenheit: " + average);
    }

    // Method to convert Celsius to Fahrenheit
    public static double convertToFahrenheit(double celsius) {
        return (celsius * (9.0 / 5.0)) + 32;
    }

    // Method to calculate average
    public static double calculateAverage(double value1, double value2) {
        return (value1 + value2) / 2;
    }

    // Method to print conversion
    public static void printConversion(double celsius, double fahrenheit) {
        System.out.println(celsius + "C converts to " + fahrenheit + "F");
    }
}
