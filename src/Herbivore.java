public class Herbivore extends Animal {
    public Herbivore(String name,String scientificName) {
        super(name);
        this.scientificName = scientificName;
    }
    
    @Override
    public String makanan() {
        return name + " (" + scientificName + ") " + "makan tumbuhan.";
    }
}