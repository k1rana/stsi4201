import java.text.DecimalFormat;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    private static final long SERVICE_FEE = 20000;
    private static final long DISCOUNT_THRESHOLD = 100000;
    private static final long DRINK_BOGO_THRESHOLD = 50000;

    private static Menu[] menus = new Menu[] {
        new Menu("Nasi Goreng", 35000, "Food"),
        new Menu("Mie Ayam", 28000, "Food"),
        new Menu("Sate Ayam", 42000, "Food"),
        new Menu("Ayam Bakar", 45000, "Food"),
        new Menu("Es Teh", 8000, "Drink"),
        new Menu("Jus Alpukat", 20000, "Drink"),
        new Menu("Kopi Susu", 18000, "Drink"),
        new Menu("Air Mineral", 7000, "Drink"),
    };
    private static int menuCount = menus.length;

    public static void main(String[] args) {
        boolean running = true;
        do {
            System.out.println("\n=== Aplikasi Restoran ===");
            System.out.println("1. Pesan Menu");
            System.out.println("2. Kelola Menu");
            System.out.println("3. Keluar");
            int choice = readIntRange("Pilih: ", 1, 3);

            switch (choice) {
                case 1:
                    handleOrder();
                    break;
                case 2:
                    manageMenu();
                    break;
                case 3:
                    running = false;
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (running);

        System.out.println("Terima kasih!");
    }

    private static void manageMenu() {
        boolean back = false;
        do {
            System.out.println("\n=== Pengelolaan Menu ===");
            System.out.println("1. Tambah Menu");
            System.out.println("2. Ubah Harga");
            System.out.println("3. Hapus Menu");
            System.out.println("4. Kembali");
            int choice = readIntRange("Pilih: ", 1, 4);

            switch (choice) {
                case 1:
                    addMenu();
                    break;
                case 2:
                    updatePrice();
                    break;
                case 3:
                    deleteMenu();
                    break;
                case 4:
                    back = true;
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (!back);
    }

    private static void addMenu() {
        int count = readIntRange("Berapa menu yang ingin ditambahkan? ", 1, 50);
        for (int i = 0; i < count; i++) {
            System.out.println("\nMenu ke-" + (i + 1));
            String name = readNonEmpty("Nama: ");
            long price = readPositiveLong("Harga: ");
            String category = readCategory("Kategori (makanan/minuman): ");

            menus = appendMenu(
                menus,
                menuCount,
                new Menu(name, price, category)
            );
            menuCount++;
        }
    }

    private static void updatePrice() {
        if (menuCount == 0) {
            System.out.println("Daftar menu kosong.");
            return;
        }

        printMenuGrouped();
        int index = readIntRange("Nomor menu: ", 1, menuCount) - 1;
        long newPrice = readPositiveLong("Harga baru: ");
        String confirm = readNonEmpty("Konfirmasi ubah? (Ya/Tidak): ");

        if (confirm.equalsIgnoreCase("Ya")) {
            menus[index].setPrice(newPrice);
            System.out.println("Harga berhasil diubah.");
        } else {
            System.out.println("Perubahan dibatalkan.");
        }
    }

    private static void deleteMenu() {
        if (menuCount == 0) {
            System.out.println("Daftar menu kosong.");
            return;
        }

        printMenuGrouped();
        int index = readIntRange("Nomor menu: ", 1, menuCount) - 1;
        String confirm = readNonEmpty("Konfirmasi hapus? (Ya/Tidak): ");

        if (confirm.equalsIgnoreCase("Ya")) {
            removeMenu(index);
            System.out.println("Menu berhasil dihapus.");
        } else {
            System.out.println("Penghapusan dibatalkan.");
        }
    }

    private static void handleOrder() {
        if (menuCount == 0) {
            System.out.println("Daftar menu kosong.");
            return;
        }

        int[] quantities = new int[menuCount];
        printMenuGrouped();

        while (true) {
            System.out.print("Masukkan nomor menu atau 'selesai': ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("selesai")) {
                break;
            }

            int index;
            try {
                index = Integer.parseInt(input) - 1;
            } catch (NumberFormatException e) {
                System.out.println("Input tidak valid. Coba lagi.");
                continue;
            }

            if (index < 0 || index >= menuCount) {
                System.out.println("Nomor menu tidak ditemukan. Coba lagi.");
                continue;
            }

            int qty = readIntRange("Jumlah: ", 1, 100);
            quantities[index] += qty;
            System.out.println("Ditambahkan.");
        }

        if (!hasOrder(quantities)) {
            System.out.println("Belum ada pesanan.");
            return;
        }

        printReceipt(quantities);
    }

    private static void printReceipt(int[] quantities) {
        long subtotal = 0;
        long bogoDiscount = 0;
        boolean hasDrink = false;

        for (int i = 0; i < menuCount; i++) {
            int qty = quantities[i];
            if (qty > 0) {
                long price = menus[i].getPrice();
                long itemTotal = price * qty;
                subtotal += itemTotal;

                if (menus[i].getCategory().equals("Drink")) {
                    hasDrink = true;
                    bogoDiscount += price * (qty / 2);
                }
            }
        }

        long percentDiscount = 0;
        if (subtotal > DISCOUNT_THRESHOLD) {
            percentDiscount = (subtotal * 10) / 100;
        }

        if (subtotal > DRINK_BOGO_THRESHOLD) {
            if (!hasDrink) {
                bogoDiscount = 0;
            }
        } else {
            bogoDiscount = 0;
        }

        long totalDiscount = percentDiscount + bogoDiscount;
        long afterDiscount = subtotal - totalDiscount;
        long tax = (afterDiscount * 10) / 100;
        long grandTotal = afterDiscount + tax + SERVICE_FEE;

        System.out.println("\n=== Struk ===");
        System.out.printf(
            "%-3s %-20s %5s %12s %12s%n",
            "No",
            "Menu",
            "Jml",
            "Harga",
            "Total"
        );

        for (int i = 0; i < menuCount; i++) {
            int qty = quantities[i];
            if (qty > 0) {
                long price = menus[i].getPrice();
                long total = price * qty;
                System.out.printf(
                    "%-3d %-20s %5d %12s %12s%n",
                    (i + 1),
                    menus[i].getName(),
                    qty,
                    formatCurrency(price),
                    formatCurrency(total)
                );
            }
        }

        System.out.println("-------------------------------------------");
        System.out.println("Subtotal         : " + formatCurrency(subtotal));

        if (percentDiscount > 0) {
            System.out.println(
                "Diskon 10%       : -" + formatCurrency(percentDiscount)
            );
        }

        if (bogoDiscount > 0) {
            System.out.println(
                "Promo B1G1 Minuman: -" + formatCurrency(bogoDiscount)
            );
        }

        System.out.println("Pajak 10%        : " + formatCurrency(tax));
        System.out.println("Biaya Layanan    : " + formatCurrency(SERVICE_FEE));
        System.out.println("Total Bayar      : " + formatCurrency(grandTotal));
    }

    private static void printMenuGrouped() {
        System.out.println("\n=== Daftar Menu ===");
        System.out.println("== Makanan ==");
        for (int i = 0; i < menuCount; i++) {
            if (menus[i].getCategory().equals("Food")) {
                System.out.printf(
                    "%d. %s - %s%n",
                    (i + 1),
                    menus[i].getName(),
                    formatCurrency(menus[i].getPrice())
                );
            }
        }

        System.out.println("== Minuman ==");
        for (int i = 0; i < menuCount; i++) {
            if (menus[i].getCategory().equals("Drink")) {
                System.out.printf(
                    "%d. %s - %s%n",
                    (i + 1),
                    menus[i].getName(),
                    formatCurrency(menus[i].getPrice())
                );
            }
        }
    }

    private static boolean hasOrder(int[] quantities) {
        for (int qty : quantities) {
            if (qty > 0) {
                return true;
            }
        }
        return false;
    }

    private static Menu[] appendMenu(Menu[] current, int count, Menu newMenu) {
        Menu[] result = new Menu[count + 1];
        for (int i = 0; i < count; i++) {
            result[i] = current[i];
        }
        result[count] = newMenu;
        return result;
    }

    private static void removeMenu(int removeIndex) {
        Menu[] result = new Menu[menuCount - 1];
        int target = 0;

        for (int i = 0; i < menuCount; i++) {
            if (i != removeIndex) {
                result[target] = menus[i];
                target++;
            }
        }

        menus = result;
        menuCount--;
    }

    private static int readIntRange(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException ignored) {}
            System.out.println(
                "Input harus antara " + min + " dan " + max + "."
            );
        }
    }

    private static long readPositiveLong(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                long value = Long.parseLong(input);
                if (value > 0) {
                    return value;
                }
            } catch (NumberFormatException ignored) {}
            System.out.println("Input harus angka positif.");
        }
    }

    private static String readNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Input tidak boleh kosong.");
        }
    }

    private static String readCategory(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("makanan") || input.equals("food")) {
                return "Food";
            } else if (input.equals("minuman") || input.equals("drink")) {
                return "Drink";
            } else {
                System.out.println("Kategori harus makanan/minuman.");
            }
        }
    }

    private static String formatCurrency(long amount) {
        DecimalFormat df = new DecimalFormat("#,###");
        return "Rp " + df.format(amount);
    }
}
