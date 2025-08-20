package QuestArtifact;

public class Artifact {
    private String name;
    private int rarity;
    private boolean isCursed;
    private static int totalArtifacts = 0;

    public Artifact(String name, int rarity, boolean isCursed) {
        boolean hasErrors = false;
        
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Error: Artifact name cannot be null or empty");
            this.name = "Unknown";
            hasErrors = true;
        } else {
            this.name = name;
        }

        if (rarity < 1 || rarity > 5) {
            System.out.println("Error: Rarity must be between 1 and 5");
            this.rarity = 1;
            hasErrors = true;
        } else {
            this.rarity = rarity;
        }

        this.isCursed = isCursed;
        totalArtifacts++;
    }

    public String getName() {
        return name;
    }

    public int getRarity() {
        return rarity;
    }

    public boolean isCursed() {
        return isCursed;
    }

    public static int getTotalArtifacts() {
        return totalArtifacts;
    }

    public String useArtifact() {
        if (isCursed) {
            return "The artifact is cursed! Beware!";
        } else {
            return "You use the " + name + " artifact. It glows with magical power!";
        }
    }

    public String toString() {
        return "Artifact{name='" + name + "', rarity=" + rarity + ", isCursed=" + isCursed + "}";
    }

    public static void resetTotalArtifacts() {
        totalArtifacts = 0;
    }
    public static void main(String[] args) {
        
        Artifact artifact1 = new Artifact("Excalibur", 5, false);
        System.out.println(artifact1);
        
        System.out.println(artifact1.useArtifact());
        
        Artifact artifact2 = new Artifact("", 3, true);
        
        System.out.println(artifact2);
        
        Artifact artifact3 = new Artifact("Pandora's Box", 0, true);
        
        System.out.println(artifact3);
        
        Artifact artifact4 = new Artifact("", 6, false);
        
        System.out.println(artifact4); 
        
        System.out.println("Total artifacts created: " + Artifact.getTotalArtifacts());
        
        }
}
