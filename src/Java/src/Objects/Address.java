package Objects;

class Address{
    private String street;
    private String city;

    public Address(String street, String city){  //constractor
        this.street = street;
        this.city = city;
    }

    public String getStreet(){
        return street;
    }
    public String getCity(){
        return city;
    }
    public void setStreet(String street){
        this.street = street;
    }
    public void setCity(String city){
        this.city = city;
    }

    @Override
    public String toString(){
        return street + "," + city;
    }
}

