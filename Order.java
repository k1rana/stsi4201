import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Order {
    private ArrayList<MenuItem> orderedItems;
    private ArrayList<Integer> orderedQuantities;

    public Order() {
        orderedItems = new ArrayList<MenuItem>();
        orderedQuantities = new ArrayList<Integer>();
    }

    public void addOrder(MenuItem item, int quantity) {
        if (item instanceof Diskon) {
            System.out.println("Diskon tidak perlu dipesan. Diskon diterapkan otomatis saat hitung total.");
            return;
        }

        for (int i = 0; i < orderedItems.size(); i++) {
            if (orderedItems.get(i).getName().equalsIgnoreCase(item.getName())) {
                orderedQuantities.set(i, orderedQuantities.get(i) + quantity);
                return;
            }
        }

        orderedItems.add(item);
        orderedQuantities.add(quantity);
    }

    public boolean isEmpty() {
        return orderedItems.isEmpty();
    }

    public double calculateSubtotal() {
        double subtotal = 0;
        for (int i = 0; i < orderedItems.size(); i++) {
            subtotal += orderedItems.get(i).getPrice() * orderedQuantities.get(i);
        }
        return subtotal;
    }

    public double calculateDiscount(Menu menu) {
        double discountPercent = 0;
        for (int i = 0; i < menu.getItemCount(); i++) {
            try {
                MenuItem item = menu.getItem(i);
                if (item instanceof Diskon) {
                    Diskon discountItem = (Diskon) item;
                    if (discountItem.getDiscount() > discountPercent) {
                        discountPercent = discountItem.getDiscount();
                    }
                }
            } catch (MenuNotFoundException e) {
                System.out.println(e.getMessage());
            }
        }
        return calculateSubtotal() * discountPercent / 100;
    }

    public double calculateTotal(Menu menu) {
        double subtotal = calculateSubtotal();
        double discount = calculateDiscount(menu);
        return subtotal - discount;
    }

    public String createReceipt(Menu menu) {
        StringBuilder receipt = new StringBuilder();
        double subtotal = calculateSubtotal();
        double discount = calculateDiscount(menu);
        double total = subtotal - discount;

        receipt.append("=== Struk Pesanan ===\n");
        for (int i = 0; i < orderedItems.size(); i++) {
            MenuItem item = orderedItems.get(i);
            int quantity = orderedQuantities.get(i);
            double itemTotal = item.getPrice() * quantity;
            receipt.append(i + 1)
                .append(". ")
                .append(item.getName())
                .append(" x")
                .append(quantity)
                .append(" @ Rp ")
                .append(String.format("%.0f", item.getPrice()))
                .append(" = Rp ")
                .append(String.format("%.0f", itemTotal))
                .append("\n");
        }
        receipt.append("----------------------\n");
        receipt.append("Subtotal : Rp ").append(String.format("%.0f", subtotal)).append("\n");
        receipt.append("Diskon   : Rp ").append(String.format("%.0f", discount)).append("\n");
        receipt.append("Total    : Rp ").append(String.format("%.0f", total)).append("\n");
        return receipt.toString();
    }

    public void displayReceipt(Menu menu) {
        System.out.println(createReceipt(menu));
    }

    public void saveReceipt(String fileName, Menu menu) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(fileName));
        writer.write(createReceipt(menu));
        writer.close();
    }

    public String loadReceipt(String fileName) throws IOException {
        File file = new File(fileName);
        if (!file.exists()) {
            return "File struk belum ada.";
        }

        BufferedReader reader = new BufferedReader(new FileReader(fileName));
        StringBuilder content = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            content.append(line).append("\n");
        }
        reader.close();
        return content.toString();
    }
}
