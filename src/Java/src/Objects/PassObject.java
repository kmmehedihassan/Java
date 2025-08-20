package Objects;

class Car{
    String name;

    Car(String name){
        this.name = name;
    }
}

public class PassObject {
    public static void main(String[] args) {
        Car c1 = new Car("BMW");  //BMW
        changeName(c1);
        System.out.println(c1.name);
    }

    public static void changeName(Car c1) {
        c1.name = "Audi"; 
    }
}
