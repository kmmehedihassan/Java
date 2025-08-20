package CarDriver;

public class Main {

    public static void fillDrivers(Driver[] drivers) {
        drivers[0] = new Driver("Arisu", "1985-03-12", 2024, false);
        drivers[1] = new Driver("Usagi", "1978-07-25", 2023, true);
        drivers[2] = new Driver("Naruto", "1990-11-05", 2025, false);
        drivers[3] = new Driver("Luffy", "1988-01-30", 2022, true);
    }

    public static void printAllDrivers(Driver[] drivers) {
        System.out.println("\nAll Drivers:");
        for (int i = 0; i < drivers.length; i++) {
            System.out.println(drivers[i]);
        }
    }

    public static void printDriversWithCars(Driver[] drivers, Car[] cars) {
        System.out.println("\nDrivers and their assigned cars:");
        for (int i = 0; i < drivers.length; i++) {
            Driver d = drivers[i];
            System.out.println(d);
            boolean foundCar = false;
            for (int j = 0; j < cars.length; j++) {
                if (cars[j].getDriver() == d) {
                    System.out.println("   " + cars[j]);
                    foundCar = true;
                }
            }
            if (!foundCar) {
                System.out.println("   (No cars assigned)");
            }
        }
    }

    
    public static int fillCars(Car[] cars) {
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
        return 10; 
    }

    public static void printAllCars(Car[] cars, int size) {
        System.out.println("\nAll Cars:");
        for (int i = 0; i < size; i++) {
            cars[i].printCar();
        }
    }

    public static void main(String[] args) {
        Driver[] drivers = new Driver[4];
        fillDrivers(drivers);

        printAllDrivers(drivers);

        System.out.println("\nUpdating license expiry years:");
        drivers[0].updateLicenseExpiryYear(2026); 
        drivers[1].updateLicenseExpiryYear(2021); 
        drivers[3].updateLicenseExpiryYear(2023); 

        printAllDrivers(drivers);

        Car[] cars = new Car[10];
        int carCount = fillCars(cars);

        printAllCars(cars, carCount);


        cars[0].setDriver(drivers[0]);
        cars[1].setDriver(drivers[1]);
        cars[2].setDriver(drivers[0]); 
        cars[3].setDriver(drivers[2]);
        cars[6].setDriver(drivers[3]);


        printAllCars(cars, carCount);

        System.out.println("\n Changing/Removing Drivers ");
        cars[2].removeDriver();           
        cars[1].setDriver(drivers[2]);      

        printAllCars(cars, carCount);
        printDriversWithCars(drivers, cars);
    }
}
