import java.util.ArrayList;

public class Menu {
    private ArrayList<String> meals;

    public Menu(){
        this.meals = new ArrayList<>();
    }

    public void addMeal(String meal){
        if (!(this.meals.contains(meal))){
            this.meals.add(meal);
        }
    }

    public void printMeals(){
        for (int i = 0; i < meals.size(); i++){
            String string = this.meals.get(i);
            System.out.println(string);

        }
    }
}
