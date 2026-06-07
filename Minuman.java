public class Minuman extends MenuItem {
    private String drinkType;

    public Minuman(String name, double price, String drinkType) {
        super(name, price, "Minuman");
        this.drinkType = drinkType;
    }

    public String getDrinkType() {
        return drinkType;
    }

    public void setDrinkType(String drinkType) {
        this.drinkType = drinkType;
    }

    @Override
    public void displayMenu() {
        System.out.printf("[Minuman] %s - %s - Rp %.0f%n", getName(), drinkType, getPrice());
    }

    @Override
    public String toFileString() {
        return "Minuman|" + getName() + "|" + getPrice() + "|" + drinkType;
    }
}
