package Objects;  

class Person implements Cloneable {
    private String name;
    private int age;

    // Constructor
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Copy Constructor (Deep Copy)
    public Person(Person other) {
        this.name = other.name;
        this.age = other.age;
    }

    // Clone Method (Deep Copy)
    @Override
    public Person clone() {
        
        /*
        try {
            return (Person) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
        */
        return new Person(this.name, this.age);
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    // toString method
    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + "}";
    }
}

public class DeepCopyTest {
    public static void main(String[] args) {
        // Assigning Reference (Shallow Copy)
        Person person1 = new Person("Aarav", 30);
        Person person2 = person1;
        System.out.println("Case 1: " + (person1 == person2)); // true (same reference)

        // Copy Constructor (Deep Copy)
        Person person3 = new Person("Sara", 25);
        Person person4 = new Person(person3); //person 4 Sara /person 3 and person 4 different object
        System.out.println("Case 2: " + (person3 == person4)); // false (new object)

        // Clone Method (Deep Copy)
        Person person5 = new Person("Ibrahim", 40);
        Person person6 = person5.clone(); //new object 
        System.out.println("Case 3: " + (person5 == person6)); // false (new object)

        // Assigning Array Reference (Shallow Copy)
        Person[] persons1 = { new Person("Luffy", 35), new Person("Ace", 28) };
        Person[] persons2 = persons1;
        System.out.println("Case 4: " + (persons1 == persons2)); // true (same reference)
        System.out.println("Case 4: " + (persons1[0] == persons2[0])); // true (same reference)

        // Copy Constructor for Arrays (Deep Copy)
        Person[] persons3 = { new Person("Boa", 45), new Person("Crocodile", 32) };
        Person[] persons4 = new Person[persons3.length];
        for (int i = 0; i < persons3.length; i++) {
            persons4[i] = new Person(persons3[i]);
        }
        System.out.println("Case 5: " + (persons3 == persons4)); // false (new array)
        System.out.println("Case 5: " + (persons3[0] == persons4[0])); // false (deep copy)

        // Cloning an Array and Objects (Deep Copy)
        Person[] persons5 = { new Person("", 50), new Person("Sabo", 27) };
        Person[] persons6 = new Person[persons5.length]; // Create a new array
        for (int i = 0; i < persons5.length; i++) {
            persons6[i] = persons5[i].clone(); // Deep clone each element
        }
        System.out.println("Case 6: " + (persons5 == persons6)); // false (new array)
        System.out.println("Case 6: " + (persons5[0] == persons6[0])); // false (deep copy)
    }
}
