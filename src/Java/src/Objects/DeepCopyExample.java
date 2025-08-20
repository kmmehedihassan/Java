package Objects;


class Person implements Cloneable{
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public Person(Person other) {  //deep copy of Person's constructor
        this.name = other.name;
        this.age = other.age;
    }

    //Clone Method (Deep Copy)

    @Override
    public Person clone(){
        try {
            return (Person) super.clone();  //shallow copy 
        } catch(CloneNotSupportedException e){
            throw new AssertionError();
        }
    }

    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }

    @Override
    public String toString(){
        return "Person{name = '" +name + " ', age= " +age + "}";
    }
}
public class DeepCopyExample {
    public static void main(String[] args) {
        
        Person person1 = new Person("Naruto",19);
        Person person2 = person1;   // assigning reference (shallow copy)

        System.err.println("Case 1: " + (person1 == person2)); //true 
    }
}

