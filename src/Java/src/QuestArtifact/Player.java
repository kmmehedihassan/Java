package QuestArtifact;

public class Player {
    private String name;
    private int health;
    private Artifact[] inventory;
    private int numArtifacts;

    public Player(String name, int health) {
        boolean invalidName = (name == null || name.trim().isEmpty());
        boolean invalidHealth = (health < 0 || health > 100);

        if (invalidName) {
            System.out.println("Error: Player name cannot be null or empty");
        }
        if (invalidHealth) {
            System.out.println("Error: Health must be between 0 and 100");
        }

        if (invalidName) {
            this.name = "Unknown";
        } else {
            this.name = name;
        }

        if (invalidHealth) {
            this.health = 100;
        } else {
            this.health = health;
        }

        if (invalidName || invalidHealth) {
            System.out.println("Warning: Default values assigned for invalid inputs.");
        }

      
        this.inventory = new Artifact[10];
        this.numArtifacts = 0;
    }

    public String getName() {
        return this.name;
    }

    public int getHealth() {
        return this.health;
    }


    public int getNumArtifacts() {
        return this.numArtifacts;
    }

    public boolean collectArtifact(Artifact artifact) {
        if (this.numArtifacts >= 10) {
            System.out.println("Error: Inventory is full, cannot add more artifacts.");
            return false;
        }
        this.inventory[this.numArtifacts] = artifact;
        this.numArtifacts++;
        return true;
    }

    public void takeDamage(int amount) {
        if (amount < 0) {
            System.out.println("Error: Damage amount cannot be negative.");
            return;
        }
        this.health -= amount;
        if (this.health < 0) {
            this.health = 0;
        }
    }

    public String toString() {
        return "Player{name='" + this.name + "', health=" + this.health 
                + ", numArtifacts=" + this.numArtifacts + "}";
    }
    public static void main(String[] args) {

        Player player1 = new Player("Arthur", 100);
        System.out.println(player1);

        Player player2 = new Player("", 50);

        System.out.println(player2);

        Player player3 = new Player("Lancelot",-10);

        System.out.println(player3);

        Artifact artifact = new Artifact("Excalibur", 5, false);
        player1.collectArtifact(artifact);
        System.out.println(player1);
    
        player1.takeDamage(30);
        System.out.println(player1);
        player1.takeDamage(100);
        System.out.println(player1);

       player1.takeDamage(-20);
        
        }
}
