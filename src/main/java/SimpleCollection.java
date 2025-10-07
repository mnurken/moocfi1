import java.util.ArrayList;

public class SimpleCollection {

    private String name;
    private ArrayList<String> elements;

    public SimpleCollection(String name) {
        this.name = name;
        this.elements = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public ArrayList<String> getElements() {
        return this.elements;
    }

    public void add(String element) {
        this.elements.add(element);
    }

    public String longest(){
        if (this.elements.isEmpty()){
            return null;
        }
        String returnedString = this.elements.get(0);
        for (String longElement: this.elements){
            if (longElement.length() > returnedString.length()){
                returnedString = longElement;
            }
        }
        return returnedString;
    }

    public String toString() {
        if (getElements().isEmpty()) {
            return "The collection " + getName() + " is empty";
        }

        String finalOutput = "";
        String listOfElements = "";

        for (int i = 0; i < elements.size(); i++) {
            String e = elements.get(i);

            if (i == elements.size() - 1) {
                listOfElements = listOfElements + e;
            } else {
                listOfElements = listOfElements + e + "\n";
            }
        }

        if (elements.size() == 1) {
            finalOutput = "The collection " + getName() + " has " + elements.size() + " element:\n" + listOfElements;
        } else {
            finalOutput = "The collection " + getName() + " has " + elements.size() + " elements:\n" + listOfElements;
        }
         return finalOutput;
    }
}