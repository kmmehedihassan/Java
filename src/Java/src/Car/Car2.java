package Car;

public class Car2 {
    public static class Car {
        private String make;
        private String model;
        private int year;
        private double mileage; 

        public Car(String make, String model, int year, double mileage) {
            this.make = make;
            this.model = model;
            this.year = year;
            this.mileage = mileage;
        }

        @Override
        public String toString() {
            return String.format("Car[Make=%s, Model=%s, Year=%d, Mileage=%.1f L/100km]", 
                make, model, year, mileage);
        }
    }

    public static int fillArray(Car[] cars) {
        int size = 11;
        
        cars[0] = new Car("Ford", "Focus", 2012, 7.2);
        cars[1] = new Car("Toyota", "RAV4", 2019, 8.5);
        cars[2] = new Car("Ford", "Mustang", 2015, 10.2);
        cars[3] = new Car("Toyota", "Camry", 2020, 7.5);
        cars[4] = new Car("Honda", "Civic", 2019, 6.8);
        cars[5] = new Car("Ford", "F-150", 2018, 12.4);
        cars[6] = new Car("Toyota", "Corolla", 2017, 7.1);
        cars[7] = new Car("Audi", "A4", 2019, 7.4);
        cars[8] = new Car("Ford", "Explorer", 2021, 10.5);
        cars[9] = new Car("Toyota", "Prius", 2019, 4.5);
        
        return size;
    }

    public static void printAllCars(Car[] cars, int size) {
        System.out.println("\nAll cars:");
        for (int i = 0; i < size; i++) {
            System.out.println(cars[i]);
        }
    }

    public static void printCarsByMake(Car[] cars, int size, String make) {
        System.out.println("\nCars made by " + make + ":");
        for (int i = 0; i < size; i++) {
            if (cars[i].make.equals(make)) {
                System.out.println(cars[i]);
            }
        }
    }

    public static void printCarsByYearRange(Car[] cars, int size, int startYear, int endYear) {
        if (startYear > endYear) {
            System.out.println("\nInvalid year range!");
            return;
        }
        
        System.out.printf("\nCars from %d to %d:%n", startYear, endYear);
        for (int i = 0; i < size; i++) {
            if (cars[i].year >= startYear && cars[i].year <= endYear) {
                System.out.println(cars[i]);
            }
        }
    }

    public static void printCarsWithBetterMileage(Car[] cars, int size) {
        System.out.println("\nCars with better (less) than 10 l/100km:");
        for (int i = 0; i < size; i++) {
            if (cars[i].mileage < 10) {
                System.out.println(cars[i]);
            }
        }
    }

    public static void printCarsWithWorseMileage(Car[] cars, int size) {
        System.out.println("\nCars with worse (more) than 10 l/100km:");
        for (int i = 0; i < size; i++) {
            if (cars[i].mileage >= 10) {
                System.out.println(cars[i]);
            }
        }
    }

    public static void main(String[] args) {
        Car[] cars = new Car[20];  
        int size = fillArray(cars); 
        
        printAllCars(cars, size);

        printCarsByMake(cars, size, "Ford");
        printCarsByMake(cars, size, "Toyota");
        printCarsByMake(cars, size, "Lada");

        printCarsByYearRange(cars, size, 1998, 2012);
        printCarsByYearRange(cars, size, 2019, 2020);
        printCarsByYearRange(cars, size, 2015, 2015);
        printCarsByYearRange(cars, size, 2025, 2027);

        printCarsWithBetterMileage(cars, size);
        printCarsWithWorseMileage(cars, size);
    }
}