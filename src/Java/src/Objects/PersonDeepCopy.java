package Objects;

class Person implements Cloneable{
    private String name;
    private int age;

    public Person(String name, int age){
        this.name = name;
        this.age = age;

    }

    public Person(Person other){ //deep copy of person constructor
        this.name = other.name;
        this.age = other.age;

    }

    //clone method for Deep Copy
    @Override
    public Person clone(){
        try {
            return (Person) super.clone();//creates shallow copy which means Person hasn't changed yet
        } catch(CloneNotSupportedException e){
            throw new AssertionError();
        }

    }

    public String getName(){
        return name;

    }
    public int  getAge(){
        return age;
    }

    @Override
    public String toString(){
        return "Person{name'" +name+ " ',age = " + age +"}";
    }




}

public class PersonDeepCopy {

    public static void main(String[] args) {
        Person person1 = new Person("Nayeon",  28);
        Person person2 = person1; //assigning reference (shallow copy)

        System.out.println("Case 1: " + (person1 == person2));
    }
    
}


