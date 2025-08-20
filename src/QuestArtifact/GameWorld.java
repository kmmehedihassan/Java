package QuestArtifact;

import java.util.Random;

public class GameWorld {
    private static GameWorld instance;
    private Player[] players;
    private int numPlayers;
    private Artifact[] artifacts;
    private int numArtifacts;
    private Quest[] quests;
    private int numQuests;
    
    private static final int MAX_PLAYERS = 100;
    private static final int MAX_ARTIFACTS = 50;
    private static final int MAX_QUESTS = 20;
    
    private GameWorld() {
        players = new Player[MAX_PLAYERS];
        numPlayers = 0;
        artifacts = new Artifact[MAX_ARTIFACTS];
        numArtifacts = 0;
        quests = new Quest[MAX_QUESTS];
        numQuests = 0;
    }

    public static GameWorld getInstance() {
        if (instance == null) {
            instance = new GameWorld();
        }
        return instance;
    }

    public static GameWorld resetWorld() {
        GameWorld.instance = new GameWorld();
        return GameWorld.instance;
    }

    public boolean addPlayer(Player player) {
        if (numPlayers >= MAX_PLAYERS) {
            System.out.println("Error: Cannot add more players to the GameWorld.");
            return false;
        }
        
        if (player != null) {
            players[numPlayers] = player;
            numPlayers++;
            return true;
        }
        return false;
    }

    public boolean addArtifact(Artifact artifact) {
        if (numArtifacts >= MAX_ARTIFACTS) {
            System.out.println("Error: Cannot add more artifacts to the GameWorld.");
            return false;
        }
        
        if (artifact != null) {
            artifacts[numArtifacts] = artifact;
            numArtifacts++;
            return true;
        }
        return false;
    }

    public boolean addQuest(Quest quest) {
        if (numQuests >= MAX_QUESTS) {
            System.out.println("Error: Cannot add more quests to the GameWorld.");
            return false;
        }
        
        if (quest != null) {
            quests[numQuests] = quest;
            numQuests++;
            return true;
        }
        return false;
    }

    public Artifact getRandomArtifact() {
        if (numArtifacts == 0) {
            System.out.println("Error: No artifacts available in the GameWorld.");
            return null;
        }
        
        Random random = new Random();
        int randomIndex = random.nextInt(numArtifacts);
        return artifacts[randomIndex];
    }

    public Player[] getPlayers() {
        Player[] result = new Player[numPlayers];
        for (int i = 0; i < numPlayers; i++) {
            result[i] = players[i];
        }
        return result;
    }

    public Quest[] getQuests() {
        Quest[] result = new Quest[numQuests];
        for (int i = 0; i < numQuests; i++) {
            result[i] = quests[i];
        }
        return result;
    }
    public static void main(String[] args) {
    GameWorld world = GameWorld.getInstance();

    Player player1 = new Player("Arthur", 100);
    Player player2 = new Player("Merlin", 90);
    world.addPlayer(player1);
    world.addPlayer(player2);
 
    Artifact artifact1 = new Artifact("Excalibur", 5, false);
    Artifact artifact2 = new Artifact("Pandora's Box", 4, true);
    world.addArtifact(artifact1);
    world.addArtifact(artifact2);
 
    Quest quest1 = new Quest("Defend the Village", 5);
    Quest quest2 = new Quest("Find the Holy Grail", 7);
    world.addQuest(quest1);
    world.addQuest(quest2);
 
    for (Player player : world.getPlayers()) {
        System.out.println(player);
    }
    for (Quest quest : world.getQuests()) {
        System.out.println(quest);
    }
 
    Artifact randomArtifact = world.getRandomArtifact();
    System.out.println("Random Artifact: " + randomArtifact);
 
    for (int i = 0; i < 101; i++) {
        world.addPlayer(new Player("ExtraPlayer" + i, 100));
        }
    }
}
