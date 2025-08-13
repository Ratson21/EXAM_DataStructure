public abstract class Animal {
    protected String name;
    protected String scientificName;
    
    public Animal(String name) {
        this.name = name;
        this.scientificName = "";
    }
    
    // Method abstract yang harus diimplementasikan oleh class turunan
    public abstract String makanan();
    
    public String getName() {
        return name;
    }

    public String getScientificName() {
        return scientificName;
    }
}