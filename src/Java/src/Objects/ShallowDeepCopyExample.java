package Objects;

public class ShallowDeepCopyExample {
    public static void main(String[] args) {
        Address originalAddress = new Address("123", "Cloud"); //address instance
        Person original = new Person("Naruto", 20, originalAddress); //original person with address

        Person shallowCopy = original.shallowCopy();
        Person deepCopy = original.deepCopy();

        System.out.println("Initial Objects:");
        System.out.println("Original " +original);
        System.out.println("Shallow Copy "+shallowCopy);
        System.out.println("Deep Copy "+deepCopy);

        System.out.println("Deep Copy "+deepCopy);
        deepCopy.getAddress().setCity("Sound");
        deepCopy.getAddress().setStreet("345");
    }
}

