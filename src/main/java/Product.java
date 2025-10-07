public class Product {
    String name;
    String location;
    int weight;

    public Product(String name, String location, int weight) {
        this.name = name;
        this.location = location;
        this.weight = weight;
    }

    public Product(String name){
        this(name, "shelf");
    }

    public Product(String name, String location){
        this(name, location, 1);
    }

    public Product(String name, int weight){
        this(name, "shelf", weight);
    }

    public String getName(){
        return this.name;
    }

    public String getLocation(){
        return this.location;
    }

    public int getWeight(){
        return this.weight;
    }

    public String toString(){
        return this.name + "(" + this.weight + ")" + " can be found from " + this.location;
    }
}
