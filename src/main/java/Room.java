import java.util.ArrayList;

public class Room {
    private ArrayList<Person>persons;

    public Room(){
        this.persons = new ArrayList<>();
    }

    public void add(Person person){
        this.persons.add(person);
    }

    public boolean isEmpty(){
        if (this.persons.isEmpty()){
            return true;
        }else {
            return false;
        }
    }

    public Person shortest(){
        Person shortPerson = persons.get(0);
        for (int i = 0; i < persons.size(); i++){
            if (this.persons.get(i).getHeight() < shortPerson.getHeight()){
                shortPerson = this.persons.get(i);
            }
        }
        return shortPerson;
    }

    public ArrayList<Person> getPersons(){
        return this.persons;
    }
}
