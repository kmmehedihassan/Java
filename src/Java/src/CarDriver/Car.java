package CarDriver;

public class Car {
    private String make;
    private String model;
    private int year;
    private double mileage;
    private Driver driver;

    public Car(String make, String model, int year, double mileage) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.mileage = mileage;
        this.driver = null;
    }

    public String getMake() { 
        return make; 
    }
    public String getModel() { 
        return model;
    }
    public int getYear() { 
        return year; 
    }
    public double getMileage() { 
        return mileage; 
    }
    public Driver getDriver() { 
        return driver; 
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public void removeDriver() {
        this.driver = null;
    }

    
    public void printCar() {
        System.out.println(this.toString());
    }

    @Override
    public String toString() {
        String driverInfo;
    
        if (driver == null) {
            driverInfo = "No driver";
        } else {
            driverInfo = driver.toString();
        }
        return String.format("Car[Make=%s, Model=%s, Year=%d, Mileage=%.1f L/100km, Driver=%s]",
                make, model, year, mileage, driverInfo);
    }
}
