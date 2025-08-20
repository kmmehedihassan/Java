package Objects;

class Person{
    String name;

    Person(String name){
        this.name = name;
    }
    
    protected void garbage(){
        System.out.println(name + " is being garbage collected!");
    }
}

public class GarbageCollectionExample {
    public static void main(String[] args) {
        Person p6 = new Person("Ace");
        p6 = new Person("Sabo");
        System.gc();
    }
}
