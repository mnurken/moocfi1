import java.util.ArrayList;

public class Stack {
    private ArrayList<String> somethings;

    public Stack (){
        this.somethings = new ArrayList<>();
    }

    public boolean isEmpty(){
        if (somethings.isEmpty()){
            return true;
        }else {
            return false;
        }
    }

    public void add(String value){

    }

}
