package Objects;

public class ReferenceExample {
    public static void main(String[] args) {
        Person p1 = new Person("Alice", 30); //creating person object and assign it's reference to p1
        System.out.println("p1: "+ p1);

        Person p2 = new Person("Aguni", 40);
        System.out.println("p2 :"+p2);

        p1 = new Person("Chisiya", 35);
        System.out.println("p1 after reassignment: "+p1);
    }
}

class Person{
    String name;
    int age;
    
    public Person(String name, int age){
        this.name = name;
        this.age = age;
    }

    public String toString(){
        return "Person(" + name  + "," + age + ")";
    }
}