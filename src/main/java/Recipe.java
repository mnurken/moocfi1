import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Scanner;

public class Recipe {
    private String name;
    private int cookingTime;
    private ArrayList<String> ingredients;

    public Recipe(String name, int cookingTime, ArrayList<String> ingredients) {
        this.name = name;
        this.cookingTime = cookingTime;
        this.ingredients = ingredients;
    }

    public String toString(){
        return this.name + ", cooking time: " + this.cookingTime;
    }
}
