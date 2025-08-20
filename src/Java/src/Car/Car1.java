package Car;

public class Car1 {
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

    public static void fillArray(Car[] cars) {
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
    }

    public static void printAllCars(Car[] cars) {
        System.out.println("\nAll cars:");
        for (int i = 0; i < cars.length; i++) {
            System.out.println(cars[i]);
        }
    }

    public static void printCarsByMake(Car[] cars, String make) {
        System.out.println("\nCars made by " + make + ":");
        for (int i = 0; i < cars.length; i++) {
            if (cars[i].make.equals(make)) {
                System.out.println(cars[i]);
            }
        }
    }

    public static void printCarsByYearRange(Car[] cars, int startYear, int endYear) {
        if (startYear > endYear) {
            System.out.println("\nInvalid year range!");
            return;
        }
        
        System.out.printf("\nCars from %d to %d:%n", startYear, endYear);
        for (int i = 0; i < cars.length; i++) {
            if (cars[i].year >= startYear && cars[i].year <= endYear) {
                System.out.println(cars[i]);
            }
        }
    }

    public static void printCarsByMileage(Car[] cars, boolean betterThan10) {
        if (betterThan10) {
            System.out.println("\nCars with better less than 10 l/100km:");
            for (int i = 0; i < cars.length; i++) {
                if (cars[i].mileage < 10) {
                    System.out.println(cars[i]);
                }
            }
        } else {
            System.out.println("\nCars with worse more than 10 l/100km:");
            for (int i = 0; i < cars.length; i++) {
                if (cars[i].mileage >= 10) {
                    System.out.println(cars[i]);
                }
            }
        }
    }

    public static void main(String[] args) {
        Car[] cars = new Car[10];
        fillArray(cars);
        
        printAllCars(cars);

        printCarsByMake(cars, "Ford");
        printCarsByMake(cars, "Toyota");
        printCarsByMake(cars, "Lada");

        printCarsByYearRange(cars, 1998, 2012);
        printCarsByYearRange(cars, 2019, 2020);
        printCarsByYearRange(cars, 2015, 2015);
        printCarsByYearRange(cars, 2025, 2027);

        printCarsByMileage(cars, true);  // Better than 10 l/100km
        printCarsByMileage(cars, false); // Worse than 10 l/100km
    }
}