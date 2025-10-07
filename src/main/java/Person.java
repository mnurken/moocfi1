public class Person {

    private String name;
    private SimpleDate birthday;
    private int height;
    private int weight;

    public Person( String name, int height){
        this(name, height, 0);

    }

    public Person(String name, int height, int weight ){
        this.name = name;
        this.weight = weight;
        this.height = height;
    }

    // other constructors and methods

    public String getName() {
        return this.name;
    }

    public int getHeight(){
        return this.height;
    }

    public int getWeight(){
        return this.getWeight();
    }

    public void setHeight(int height){
        this.height = height;
    }

    public void setWeight(int weight){
        this.weight = weight;
    }

    public SimpleDate getBirthday(){
        return this.birthday;
    }

    public boolean olderThan(Person compared) {
        if (this.getBirthday().before(compared.getBirthday())){
            return true;
        }else {
            return false;
        }
    }

    public boolean equals (Object compared){
        if (this == compared){
            return true;
        }
        if (!(compared instanceof Person)){
            return false;
        }

        Person comparedPerson = (Person) compared;
        if (this.birthday == comparedPerson.birthday && this.height == comparedPerson.height && this.weight == comparedPerson.weight){
            return true;
        }
        return false;
    }

    public String toString() {
        return this.name + " (" + this.height + " cm)";
    }
}