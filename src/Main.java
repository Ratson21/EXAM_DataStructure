import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Animal> animals = new ArrayList<>();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            System.out.println("\n=== Menu ===");
            System.out.println("1. Tambah hewan");
            System.out.println("2. Tampilkan semua hewan");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            String pilihan = scanner.nextLine().trim();
            switch (pilihan) {
                case "1":
                    tambahHewan();
                    break;
                case "2":
                    tampilkanHewan();
                    break;
                case "0":
                    running = false;
                    System.out.println("Terima kasih. Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Silakan coba lagi.");
            }
        }
    }

    private static void tambahHewan() {
        System.out.print("Nama hewan: ");
        String name = scanner.nextLine().trim();

        System.out.print("Nama ilmiah: ");
        String scientificName = scanner.nextLine().trim();

        System.out.print("Makannya (tumbuhan/daging): ");
        String diet = scanner.nextLine().trim().toLowerCase();

        Animal animal;
        if ("tumbuhan".equals(diet)) {
            animal = new Herbivore(name, scientificName);
        } else if ("daging".equals(diet)) {
            animal = new Carnivore(name, scientificName);
        } else {
            System.out.println("Input 'makannya' harus 'tumbuhan' atau 'daging'. Data tidak disimpan.");
            return;
        }

        animals.add(animal);
        System.out.println("Berhasil menambah: " + animal.makanan());
    }

    private static void tampilkanHewan() {
        if (animals.isEmpty()) {
            System.out.println("Belum ada data hewan.");
            return;
        }

        System.out.println("\nDaftar hewan:");
        int i = 1;
        for (Animal a : animals) {
            String tipe = (a instanceof Herbivore) ? "Herbivora"
                    : (a instanceof Carnivore) ? "Karnivora"
                    : "Tidak diketahui";
            System.out.println(i++ + ". " + a.getName() + " (" + a.getScientificName() + ") - " + tipe);
            System.out.println("   " + a.makanan());
        }
    }
}