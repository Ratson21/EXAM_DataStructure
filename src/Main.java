public class Main {
    public static void main(String[] args) {
        // Membuat array of Animal
        Animal[] animals = new Animal[2];
        
        // Mengisi array dengan objek Carnivore dan Herbivore
        animals[0] = new Herbivore("Rusa", "Cervidae");
        animals[1] = new Carnivore("Harimau", "Panthera tigris");
        
        // Menampilkan makanan setiap hewan
        for (Animal animal : animals) {
            System.out.println(animal.makanan());
        }
    }
}