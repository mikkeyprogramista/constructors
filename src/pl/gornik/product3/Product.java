package pl.gornik.product3;

class Product {
    private String name;
    private String category;
    private double price;
    private int amount;

    public Product(
            String name,
            String category,
            double price,
            int amount) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.amount = amount;
    }

    private void firstMethod(Product product) {
        System.out.println("Metoda inicjalizująca Produkt");
        System.out.println(product);
    }

    public void secondMethod() {
        firstMethod(this);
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
