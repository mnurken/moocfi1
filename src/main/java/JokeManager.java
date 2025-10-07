import java.util.ArrayList;
import java.util.Random;

public class JokeManager {
    private ArrayList<String> listOfJokes;

    public JokeManager(){
        this.listOfJokes = new ArrayList<>();
    }

    public void addJoke(String joke){
        this.listOfJokes.add(joke);
    }

    public String drawJoke(){
        if (this.listOfJokes.isEmpty()){
            System.out.println("Jokes are in short supply.");
        }
        Random draw = new Random();
        int idex = draw.nextInt(this.listOfJokes.size());
        return this.listOfJokes.get(idex);
    }

    public void printJokes(){
        for (String joke: this.listOfJokes){
            System.out.println(joke);
        }
    }
}
