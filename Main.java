import java.io.IOException;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final String MENU_FILE = "menu.txt";
    private static final String RECEIPT_FILE = "struk.txt";

    public static void main(String[] args) {
        Menu menu = new Menu();
        Order order = new Order();

        try {
            menu.loadFromFile(MENU_FILE);
        } catch (IOException | NumberFormatException e) {
            System.out.println("Gagal memuat menu: " + e.getMessage());
        }

        boolean running = true;
        while (running) {
            displayMainMenu();
            int choice = readInt("Pilih: ");

            switch (choice) {
                case 1:
                    addMenuItem(menu);
                    break;
                case 2:
                    menu.displayMenu();
                    break;
                case 3:
                    createOrder(menu, order);
                    break;
                case 4:
                    displayTotal(menu, order);
                    break;
                case 5:
                    displayAndSaveReceipt(menu, order);
                    break;
                case 6:
                    loadReceipt(order);
                    break;
                case 7:
                    saveMenu(menu);
                    running = false;
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }

        System.out.println("Program selesai.");
    }

    private static void displayMainMenu() {
        System.out.println("\n=== Aplikasi Manajemen Restoran ===");
        System.out.println("1. Tambah item menu");
        System.out.println("2. Tampilkan menu restoran");
        System.out.println("3. Terima pesanan pelanggan");
        System.out.println("4. Hitung total biaya pesanan");
        System.out.println("5. Tampilkan dan simpan struk pesanan");
        System.out.println("6. Muat struk dari file");
        System.out.println("7. Keluar");
    }

    private static void addMenuItem(Menu menu) {
        System.out.println("\n=== Tambah Item Menu ===");
        System.out.println("1. Makanan");
        System.out.println("2. Minuman");
        System.out.println("3. Diskon");
        int typeChoice = readInt("Pilih jenis item: ");

        String name = readText("Nama: ");
        MenuItem item;

        if (typeChoice == 1) {
            double price = readDouble("Harga: ");
            String foodType = readText("Jenis makanan: ");
            item = new Makanan(name, price, foodType);
        } else if (typeChoice == 2) {
            double price = readDouble("Harga: ");
            String drinkType = readText("Jenis minuman: ");
            item = new Minuman(name, price, drinkType);
        } else if (typeChoice == 3) {
            double discount = readDouble("Diskon (%): ");
            item = new Diskon(name, discount);
        } else {
            System.out.println("Jenis item tidak valid.");
            return;
        }

        menu.addItem(item);
        saveMenu(menu);
        System.out.println("Item berhasil ditambahkan.");
    }

    private static void createOrder(Menu menu, Order order) {
        if (menu.isEmpty()) {
            System.out.println("Daftar menu kosong.");
            return;
        }

        boolean ordering = true;
        while (ordering) {
            menu.displayMenu();
            String input = readText("Nomor menu atau selesai: ");

            if (input.equalsIgnoreCase("selesai")) {
                ordering = false;
                continue;
            }

            try {
                int index = Integer.parseInt(input) - 1;
                MenuItem item = menu.getItem(index);
                int quantity = readInt("Jumlah: ");
                if (quantity <= 0) {
                    System.out.println("Jumlah harus lebih dari 0.");
                    continue;
                }
                order.addOrder(item, quantity);
                System.out.println("Pesanan ditambahkan.");
            } catch (NumberFormatException e) {
                System.out.println("Input nomor harus berupa angka.");
            } catch (MenuNotFoundException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static void displayTotal(Menu menu, Order order) {
        if (order.isEmpty()) {
            System.out.println("Belum ada pesanan.");
            return;
        }

        System.out.printf("Subtotal : Rp %.0f%n", order.calculateSubtotal());
        System.out.printf("Diskon   : Rp %.0f%n", order.calculateDiscount(menu));
        System.out.printf("Total    : Rp %.0f%n", order.calculateTotal(menu));
    }

    private static void displayAndSaveReceipt(Menu menu, Order order) {
        if (order.isEmpty()) {
            System.out.println("Belum ada pesanan.");
            return;
        }

        order.displayReceipt(menu);
        try {
            order.saveReceipt(RECEIPT_FILE, menu);
            System.out.println("Struk disimpan ke " + RECEIPT_FILE);
        } catch (IOException e) {
            System.out.println("Gagal menyimpan struk: " + e.getMessage());
        }
    }

    private static void loadReceipt(Order order) {
        try {
            System.out.println(order.loadReceipt(RECEIPT_FILE));
        } catch (IOException e) {
            System.out.println("Gagal memuat struk: " + e.getMessage());
        }
    }

    private static void saveMenu(Menu menu) {
        try {
            menu.saveToFile(MENU_FILE);
        } catch (IOException e) {
            System.out.println("Gagal menyimpan menu: " + e.getMessage());
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka bulat.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka.");
            }
        }
    }

    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Input tidak boleh kosong.");
        }
    }
}
