package Objects;

class Person{
    private String name;
    private int age;
    private Address address;

    public Person(String name, int age, Address address){
        this.name = name;
        this.age = age;
        this.address = address;
    }

    //Shallow Copy: will copy same name,age,address as reference

    public Person shallowCopy(){
        return new Person(this.name, this.age, this.address);
    }

    //DeepCopy : will copy name and age and create a new Address(copy of the original)
    public Person deepCopy(){
        Address newAddress = new Address(this.address.getCity(), this.address.getStreet());
        return new Person(this.name, this.age, newAddress);
    }

    public Address getAddress(){
        return address;
    }

    public String toString(){
        return "Person("+ name + "," + age + "," + address + ")";
    }
}