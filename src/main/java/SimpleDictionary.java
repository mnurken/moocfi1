import java.util.ArrayList;
import java.util.HashMap;

public class SimpleDictionary {
    private HashMap<String, String> translations;

    public SimpleDictionary(){
        this.translations = new HashMap<>();
    }

    public void add(String word, String translation){
        this.translations.put(word, translation);
    }
}
