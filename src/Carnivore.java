public class Carnivore extends Animal {
    public Carnivore(String name, String scientificName) {
        super(name);
        this.scientificName = scientificName;
    }
    
    @Override
    public String makanan() {
        return name + " (" + scientificName + ") " + "makan daging.";
    }
}