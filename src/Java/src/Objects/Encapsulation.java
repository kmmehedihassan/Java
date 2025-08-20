package Objects;

class Anime{
    private String name;
    private int rating;

    Anime(String name, int rating){
        this.name = name;
        this.rating = rating;
    }

    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
}
public class Encapsulation {
    public static void main(String[] args) {
        Anime a = new Anime("One Piece", 9);
        System.out.println(a.getName()); //One Piece
        a.setName("Bleach");
        System.out.println(a.getName());
    }
}
