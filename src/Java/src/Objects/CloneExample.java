package Objects;

class Person implements Cloneable {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public Person clone() {
        try {
            return (Person) super.clone(); // Performs a shallow copy
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}

public class CloneExample {
    public static void main(String[] args) {
        Person p1 = new Person("Luffy", 19);
        Person p2 = p1.clone(); // Cloning p1

        System.out.println(p1 == p2); // false (different objects) //same content Luffy 19
        System.out.println(p1.name.equals(p2.name)); // true (same data) 
    }
}
