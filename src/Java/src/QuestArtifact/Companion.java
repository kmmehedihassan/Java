package QuestArtifact;

public class Companion {
    private String name;
    private String role;
    private String ability;
    private int power;
    private Player owner;

    public Companion(String name, String role, int power, Player owner) {
        boolean hasInvalidInputs = false;

        if (name == null || name.trim().isEmpty()) {
            System.out.println("Error: Companion name cannot be null or empty");
            this.name = "Unknown";
            hasInvalidInputs = true;
        } else {
            this.name = name;
        }


        if (role == null || role.trim().isEmpty() || 
            (!role.equals("Mage") && !role.equals("Warrior") && !role.equals("Healer"))) {
            System.out.println("Error: Companion role should be a Mage, Warrior, or Healer");
            this.role = "Unknown Role Type";
            this.ability = "rolls around on the ground...";
            hasInvalidInputs = true;
        } else {
            this.role = role;
            switch (role) {
                case "Mage":
                    this.ability = "casts a fireball!";
                    break;
                case "Warrior":
                    this.ability = "swings a mighty sword!";
                    break;
                case "Healer":
                    this.ability = "heals the party!";
                    break;
            }
        }

        if (power < 1 || power > 100) {
            System.out.println("Error: Power must be between 1 and 100");
            this.power = 1;
            hasInvalidInputs = true;
        } else {
            this.power = power;
        }

        if (owner == null) {
            System.out.println("Error: Companion must be assigned to a valid Player");
            this.owner = new Player("Default Player", 100);
            hasInvalidInputs = true;
        } else {
            this.owner = owner;
        }

        if (hasInvalidInputs) {
            System.out.println("Warning: Default values assigned for invalid inputs.");
        }
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public int getPower() {
        return power;
    }

    public Player getOwner() {
        return owner;
    }

    public String useAbility() {
        if (role.equals("Unknown Role Type")) {
            return name + " rolls around on the ground...";
        }
        return role + " " + ability;
    }

    public String toString() {
        return "Companion{name='" + name + "', role='" + role + 
               "', power=" + power + ", owner=" + owner.getName() + "}";
    }
    public static void main(String[] args) {
        Player player = new Player("Arthur", 100);
        
        Companion companion1 = new Companion("Merlin", "Mage", 80, player);
        System.out.println(companion1);
       
        System.out.println(companion1.useAbility());
        
        Companion companion2 = new Companion("", "Warrior", 50, player);
        
        System.out.println(companion2);
        
        Companion companion3 = new Companion("Lancelot", "", 70, player);
       
        System.out.println(companion3);
        
        System.out.println(companion3.useAbility());
        
        Companion companion4 = new Companion("Galahad", "Healer", 150, player);
        
        System.out.println(companion4);
        
        Companion companion5 = new Companion("Tristan", "Mage", 60, null);
        
        System.out.println(companion5);
        
        }
}
