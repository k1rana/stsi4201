public class Makanan extends MenuItem {
    private String foodType;

    public Makanan(String name, double price, String foodType) {
        super(name, price, "Makanan");
        this.foodType = foodType;
    }

    public String getFoodType() {
        return foodType;
    }

    public void setFoodType(String foodType) {
        this.foodType = foodType;
    }

    @Override
    public void displayMenu() {
        System.out.printf("[Makanan] %s - %s - Rp %.0f%n", getName(), foodType, getPrice());
    }

    @Override
    public String toFileString() {
        return "Makanan|" + getName() + "|" + getPrice() + "|" + foodType;
    }
}
