package QuestArtifact;

public class Quest {
    private String description;
    private int difficulty;
    private Companion[] companions;
    private int numCompanions;
    private static final int MAX_COMPANIONS = 5;

    public Quest(String description, int difficulty) {
        if (description == null || description.trim().isEmpty()) {
            System.out.println("Error: Quest description cannot be null or empty");
            this.description = "Unnamed Quest";
        } else {
            this.description = description;
        }

        if (difficulty < 1 || difficulty > 10) {
            System.out.println("Error: Difficulty must be between 1 and 10");
            this.difficulty = 1;
        } else {
            this.difficulty = difficulty;
        }

        this.companions = new Companion[MAX_COMPANIONS];
        this.numCompanions = 0;
    }

    public String getDescription() {
        return description;
    }

    public int getDifficulty() {
        return difficulty;
    }

    public int getNumCompanions() {
        return numCompanions;
    }

    public boolean addRequiredCompanion(Companion companion) {
        if (numCompanions >= MAX_COMPANIONS) {
            System.out.println("Error: Cannot add more companions to this quest.");
            return false;
        }
        
        if (companion != null) {
            companions[numCompanions] = companion;
            numCompanions++;
            return true;
        }
        return false;
    }

    public boolean canComplete(Player player) {
        int requiredCompanions = difficulty / 2;
        if (numCompanions < requiredCompanions) {
            return false;
        }

        int totalPower = 0;
        for (int i = 0; i < numCompanions; i++) {
            totalPower += companions[i].getPower();
        }
        if (totalPower < 10 * difficulty) {
            return false;
        }

        if (player.getNumArtifacts() < numCompanions) {
            return false;
        }

        return true;
    }

    public String attemptQuest(Player player) {
        if (canComplete(player)) {
            return "Quest completed successfully! " + description;
        } else {
            player.takeDamage(difficulty * 10);
            return "Quest failed! The player has taken damage.";
        }
    }

    public String toString() {
        return "Quest{description='" + description + "', difficulty=" + 
               difficulty + ", numCompanions=" + numCompanions + "}";
    }

    public static void main(String[] args) {
        Player player = new Player("Arthur", 100);
        
        Quest quest = new Quest("Defend the Village", 5);
        System.out.println(quest);
        
        Companion mage = new Companion("Merlin", "Mage", 80, player);
        Companion warrior = new Companion("Lancelot", "Warrior", 70, player);
        quest.addRequiredCompanion(mage);
        quest.addRequiredCompanion(warrior);
        
        System.out.println("Can complete quest: " + quest.canComplete(player)); // false
        player.collectArtifact(new Artifact("Magic Wand", 5, false));
        
       player.collectArtifact(new Artifact("Shield", 5, false));
        System.out.println("Can complete quest: " + quest.canComplete(player)); // true
        
        System.out.println(quest.attemptQuest(player));
       
        }
}
