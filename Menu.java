public class Menu {

    private String name;
    private long price;
    private String category;

    public Menu(String name, long price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public long getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }

    public void setPrice(long price) {
        this.price = price;
    }
}
