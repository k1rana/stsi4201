import java.util.Scanner;

// Kelas utama untuk aplikasi restoran
public class Main {
    // Array untuk menyimpan item menu
    static Menu[] foodMenu = {
        new Menu("Nasi Padang", 25000, "food"),
        new Menu("Ayam Bakar", 30000, "food"),
        new Menu("Sate Ayam", 20000, "food"),
        new Menu("Rendang", 35000, "food")
    };
    static Menu[] drinkMenu = {
        new Menu("Teh Manis", 8000, "drink"),
        new Menu("Jus Alpukat", 15000, "drink"),
        new Menu("Kopi Hitam", 10000, "drink"),
        new Menu("Es Jeruk", 12000, "drink")
    };

    // Array untuk menyimpan detail pesanan
    static String[] orderedNames = new String[4];
    static int[] orderedQty = new int[4];
    static int[] orderedPrice = new int[4];
    static String[] orderedCategory = new String[4];

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        showMenu();
        takeOrder(input);
        printReceipt();
    }

    // Menampilkan menu berdasarkan kategori
    static void showMenu() {
        System.out.println("==== DAFTAR MENU MAKANAN ====");
        for (int i = 0; i < foodMenu.length; i++) {
            System.out.println((i+1) + ". " + foodMenu[i].name + " - Rp " + foodMenu[i].price);
        }
        System.out.println("\n==== DAFTAR MENU MINUMAN ====");
        for (int i = 0; i < drinkMenu.length; i++) {
            System.out.println((i+1) + ". " + drinkMenu[i].name + " - Rp " + drinkMenu[i].price);
        }
        System.out.println();
    }

    // Menerima pesanan dari pengguna
    static void takeOrder(Scanner input) {
        System.out.println("Masukkan pesanan Anda (maksimal 4, format: Nama Menu = Jumlah):");
        for (int i = 0; i < 4; i++) {
            System.out.print("Pesanan ke-" + (i+1) + ": ");
            String line = input.nextLine();
            if (line.trim().isEmpty()) break;
            String[] parts = line.split("=");
            if (parts.length != 2) continue;
            String name = parts[0].trim();
            int qty = Integer.parseInt(parts[1].trim());
            Menu menu = findMenu(name);
            if (menu != null) {
                orderedNames[i] = menu.name;
                orderedQty[i] = qty;
                orderedPrice[i] = menu.price;
                orderedCategory[i] = menu.category;
            }
        }
    }

    // Mencari menu berdasarkan nama
    static Menu findMenu(String name) {
        for (Menu m : foodMenu) {
            if (m.name.equalsIgnoreCase(name)) return m;
        }
        for (Menu m : drinkMenu) {
            if (m.name.equalsIgnoreCase(name)) return m;
        }
        return null;
    }

    // Mencetak struk pesanan
    static void printReceipt() {
        int subtotal = 0;
        int minumanIdx = -1;
        int minumanQty = 0;
        System.out.println("\n==== STRUK PEMBAYARAN ====");
        System.out.printf("%-20s %-10s %-10s %-10s\n", "Menu", "Jumlah", "Harga", "Total");
        for (int i = 0; i < 4; i++) {
            if (orderedNames[i] == null) continue;
            int total = orderedQty[i] * orderedPrice[i];
            subtotal += total;
            System.out.printf("%-20s %-10d %-10d %-10d\n", orderedNames[i], orderedQty[i], orderedPrice[i], total);
            // Cek minuman untuk promo beli 1 gratis 1
            if (orderedCategory[i] != null && orderedCategory[i].equals("drink") && minumanIdx == -1) {
                minumanIdx = i;
                minumanQty = orderedQty[i];
            }
        }
        double tax = subtotal * 0.10;
        int service = 20000;
        double total = subtotal + tax + service;
        boolean discount = false;
        boolean promo = false;
        double discountAmount = 0;
        int promoAmount = 0;
        // Diskon 10% jika subtotal > 100000
        if (subtotal > 100000) {
            discount = true;
            discountAmount = total * 0.10;
            total -= discountAmount;
        }
        // Beli 1 gratis 1 minuman jika subtotal > 50000
        if (subtotal > 50000 && minumanIdx != -1) {
            promo = true;
            promoAmount = orderedPrice[minumanIdx] * minumanQty;
            total -= promoAmount;
        }
        System.out.println("-------------------------------");
        System.out.printf("%-20s : Rp %d\n", "Subtotal", subtotal);
        System.out.printf("%-20s : Rp %.0f\n", "Pajak (10%)", tax);
        System.out.printf("%-20s : Rp %d\n", "Biaya Pelayanan", service);
        if (discount) {
            System.out.printf("%-20s : -Rp %.0f\n", "Diskon (10%)", discountAmount);
        }
        if (promo) {
            System.out.printf("%-20s : -Rp %d\n", "Promo Beli 1 Gratis 1 Minuman", promoAmount);
        }
        System.out.printf("%-20s : Rp %.0f\n", "Total Bayar", total);
        System.out.println("===============================");
    }
}
