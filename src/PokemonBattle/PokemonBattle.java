package PokemonBattle;

import java.util.Random;

public class PokemonBattle {
    public static void main(String[] args) {

        Pokemon pikachu = new Pokemon("Pikachu", 25, 100, 50, 0.9);
        Pokemon charmander = new Pokemon("Charmander", 15, 100, 45, 0.8);
        
        Pokemon first, second;
        if (pikachu.getSpeed() > charmander.getSpeed()) {
            first = pikachu;
            second = charmander;
        } else {
            first = charmander;
            second = pikachu;
        }
        
        System.out.println(first.attack(second));
        if (!second.isFainted()) {
            System.out.println(second.attack(first));
        }
        
        System.out.println("\nFinal Status:");
        System.out.println(pikachu);
        System.out.println(charmander);
    }
}

class Pokemon {
    private String name;
    private int level;
    private double hp;
    private double speed;   
    private double accuracy;
    private String specialAttackMove;
    private static int totalPokemon = 0;

    private Random random = new Random();

    public Pokemon(String name, int level, double hp, double speed, double accuracy) {
        this.name = name;
        this.level = level;
        this.hp = hp;
        this.speed = speed;      
        this.accuracy = accuracy;
        this.specialAttackMove = determinedSpecialMove();
        totalPokemon++;
    }


    private String determinedSpecialMove() {
        if (level >= 1 && level <= 20) {
            return "Tackle";     
        } else if (level >= 21 && level <= 50) {
            return "Thunderbolt"; 
        } else if (level >= 51 && level <= 100) {
            return "Hyper Beam"; 
        } else {
            return "Unknown Move";
        }
    }

    private double getBaseDamage() {
        if (level >= 1 && level <= 20) {
            return 10;
        } else if (level >= 21 && level <= 50) {
            return 25;
        } else if (level >= 51 && level <= 100) {
            return 50;
        } else {
            return 0;
        }
    }
    public String attack(Pokemon target) {
        double baseDamage = getBaseDamage();
        double multiplier = random.nextDouble() * accuracy; 
        double finalDamage = baseDamage * multiplier;
        finalDamage = Math.round(finalDamage * 10.0) / 10.0; // round to one decimal

        String result = name + " used " + specialAttackMove 
            + "! It dealt " + finalDamage + " damage to " + target.name + ".";

        String faintMsg = target.takeDamage(finalDamage);
        if (!faintMsg.isEmpty()) {
            result += "\n" + faintMsg;
        }
        return result;
    }

    public String takeDamage(double damage) {
        hp -= damage;
        if (hp < 0) hp = 0;
        if (hp == 0) {
            return name + " has fainted!";
        }
        return "";
    }

    public boolean isFainted() {
        return hp == 0;
    }

    public void heal(double amount) {
        while (amount > 0 && hp < 100) {
            hp++;
            amount--;
        }
    }

    public String getName() { 
        return name; 
    }
    public void setName(String name) { 
        this.name = name; 
    }

    public int getLevel() { 
        return level; 
    }
    public void setLevel(int level) { 
        this.level = level; 
        this.specialAttackMove = determinedSpecialMove();
    }

    public double getHp() { 
        return hp; 
    }
    public void setHp(double hp) { 
        this.hp = hp; 
    }

    public double getSpeed() { 
        return speed; 
    }
    public void setSpeed(double speed) { 
        this.speed = speed; 
    }

    public double getAccuracy() { 
        return accuracy; 
    }
    public void setAccuracy(double accuracy) { 
        this.accuracy = accuracy; 
    }

    public String getSpecialAttackMove() { 
        return specialAttackMove; 
    }
    public void setSpecialAttackMove(String specialAttackMove) { 
        this.specialAttackMove = specialAttackMove; 
    }

    public static int getTotalPokemon() { 
        return totalPokemon; 
    }

    @Override
    public String toString() {
        return name + " (Level " + level + ") - HP: " + hp 
            + ", Speed: " + speed 
            + ", Special Move: " + specialAttackMove;
    }
}

