public class Diskon extends MenuItem {
    private double discount;

    public Diskon(String name, double discount) {
        super(name, 0, "Diskon");
        this.discount = discount;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    @Override
    public void displayMenu() {
        System.out.printf("[Diskon] %s - %.0f%%%n", getName(), discount);
    }

    @Override
    public String toFileString() {
        return "Diskon|" + getName() + "|" + getPrice() + "|" + discount;
    }
}
