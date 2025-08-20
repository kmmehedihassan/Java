package Objects;

import java.util.ArrayList;

class Ingredient{
    private String name;
    private String quantity;

    public Ingredient(String name, String quantity){
        this.name = name;
        this.quantity = quantity;
    }

    public String toString(){
        return name + ":" + quantity;
    }
}

class Recipe{
    private String name;
    private ArrayList<Ingredient> ingredients = new ArrayList<>();

    public Recipe(String name){
        this.name = name;
    }

    public void addIngredient(String name, String quantity){
        ingredients.add(new Ingredient(name, quantity));
    }

    public String toString(){
        return name+ "Ingredients: \n" +ingredients;
    }
}

public class RecipeManagementSystem {
    public static void main(String[] args) {
        Recipe recipe = new Recipe("Pancakes");
        recipe.addIngredient("Milk", "1 cup");
        recipe.addIngredient("Egg", "2");

        System.out.println(recipe);
    }
}
