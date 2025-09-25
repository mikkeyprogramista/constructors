package pl.gornik.product;

public class Product2 {
    private String name;
    private String category;
    private double price;
    private int amount;

    public Product2(
            String name,
            String category,
            double price,
            int amount) {
        this(name, category);
        this.price = price;
        this.amount = amount;
        System.out.println("Działa 4 argumentowy!");
    }

    public Product2(String name, String category) {
        this.name = name;
        this.category = category;
        System.out.println("Działa 2 argumentowy!");
    }

    public Product2(Product2 product2) {
        this(
                product2.getName(),
                product2.getCategory(),
                product2.getPrice(),
                product2.getAmount());
        System.out.println("Działa konstruktor kopiujący");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "Product{" +
                "name='" + name + '\'' +
                ", category='" + category + '\'' +
                ", price=" + price +
                ", amount=" + amount +
                '}';
    }
}
