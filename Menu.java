import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Menu {
    private ArrayList<MenuItem> menuItems;

    public Menu() {
        menuItems = new ArrayList<MenuItem>();
    }

    public void addItem(MenuItem item) {
        menuItems.add(item);
    }

    public MenuItem getItem(int index) throws MenuNotFoundException {
        if (index < 0 || index >= menuItems.size()) {
            throw new MenuNotFoundException("Nomor menu tidak ditemukan.");
        }
        return menuItems.get(index);
    }

    public int getItemCount() {
        return menuItems.size();
    }

    public boolean isEmpty() {
        return menuItems.isEmpty();
    }

    public void displayMenu() {
        if (menuItems.isEmpty()) {
            System.out.println("Daftar menu kosong.");
            return;
        }

        System.out.println("\n=== Menu Restoran ===");
        for (int i = 0; i < menuItems.size(); i++) {
            System.out.print((i + 1) + ". ");
            menuItems.get(i).displayMenu();
        }
    }

    public void saveToFile(String fileName) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(fileName));
        for (MenuItem item : menuItems) {
            writer.write(item.toFileString());
            writer.newLine();
        }
        writer.close();
    }

    public void loadFromFile(String fileName) throws IOException {
        File file = new File(fileName);
        if (!file.exists()) {
            addDefaultItems();
            saveToFile(fileName);
            return;
        }

        menuItems.clear();
        BufferedReader reader = new BufferedReader(new FileReader(fileName));
        String line;
        while ((line = reader.readLine()) != null) {
            String[] data = line.split("\\|");
            if (data.length < 4) {
                continue;
            }

            String type = data[0];
            String name = data[1];
            double price = Double.parseDouble(data[2]);
            String detail = data[3];

            if (type.equalsIgnoreCase("Makanan")) {
                addItem(new Makanan(name, price, detail));
            } else if (type.equalsIgnoreCase("Minuman")) {
                addItem(new Minuman(name, price, detail));
            } else if (type.equalsIgnoreCase("Diskon")) {
                addItem(new Diskon(name, Double.parseDouble(detail)));
            }
        }
        reader.close();
    }

    private void addDefaultItems() {
        addItem(new Makanan("Nasi Goreng", 35000, "Berat"));
        addItem(new Makanan("Mie Ayam", 28000, "Berat"));
        addItem(new Makanan("Sate Ayam", 42000, "Berat"));
        addItem(new Makanan("Ayam Bakar", 45000, "Berat"));
        addItem(new Minuman("Es Teh", 8000, "Dingin"));
        addItem(new Minuman("Jus Alpukat", 20000, "Dingin"));
        addItem(new Minuman("Kopi Susu", 18000, "Panas/Dingin"));
        addItem(new Minuman("Air Mineral", 7000, "Dingin"));
        addItem(new Diskon("Diskon Akhir Pekan", 10));
    }
}
