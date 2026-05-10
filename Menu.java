// Kelas untuk merepresentasikan item menu di restoran
public class Menu {
    // Nama item menu
    String name;
    // Harga item menu
    int price;
    // Kategori item menu (makanan atau minuman)
    String category;

    // Konstruktor untuk kelas Menu
    public Menu(String name, int price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }
}
