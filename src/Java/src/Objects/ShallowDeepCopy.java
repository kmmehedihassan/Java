package Objects;

public class ShallowDeepCopy {
    public static void main(String[] args) {
        
        Address originalAddress = new Address("123", "Cloud");
        Person original = new Person("Naruto", 20, originalAddress); //original -> Naruto 20 123,cloud

        Person shallowCopy = original.shallowCopy(); //shallowcopy -> Naruto 20 123,cloud
        Person deepCopy = original.deepCopy();  //deepcopy -> Naruto 20 123,cloud

        System.out.println("Initial Objects:");
        System.out.println("Original: " + original);
        System.out.println("Shallow Copy: " + shallowCopy);
        System.out.println("Deep Copy: " + deepCopy);

        deepCopy.getAddress().setStreet("345");
        deepCopy.getAddress().setCity("Sound"); 

        System.out.println("\nAfter modifying deep copy's address:");
        System.out.println("Original: " + original);
        System.out.println("Shallow Copy: " + shallowCopy);
        System.out.println("Deep Copy: " + deepCopy); //deepcopy -> Naruto 20 345,sound
    }
}

class Person {
    private String name;
    private int age;
    private Address address;

    public Person(String name, int age, Address address) {
        this.name = name;
        this.age = age;
        this.address = address;
    }

    public Person shallowCopy() {
        return new Person(this.name, this.age, this.address);
    }

    public Person deepCopy() {
        Address newAddress = new Address(this.address.getStreet(), this.address.getCity());
        return new Person(this.name, this.age, newAddress);
    }

    public Address getAddress() {
        return address;
    }

    @Override
    public String toString() {
        return "Person(" + name + ", " + age + ", " + address + ")";
    }
}

class Address {
    private String street;
    private String city;

    public Address(String street, String city) {
        this.street = street;
        this.city = city;
    }

    public String getStreet() {
        return street;
    }
    public String getCity() {
        return city;
    }
    public void setStreet(String street) {
        this.street = street;
    }
    public void setCity(String city) {
        this.city = city;
    }

    @Override
    public String toString() {
        return street + ", " + city;
    }
}
