package pl.gornik.product4;

class Product {
    private final long id;
    private String name;
    private String category;
    private double price;
    private int amount;
    private static long counter = 1;

    public Product(
            String name,
            String category,
            double price) {
        String resultName = name;
        if (name.length() > 5) this.name = name.substring(0, 5);
        else if (name.length() < 5) {
            for (int i = 0; i < 5 - name.length(); i++) {
                resultName += "x";
            }
            this.name = resultName;
        }
        else this.name = name;
        this.category = category;
        if (price < 0) this.price = 0.00;
        else this.price = price;
        this.id = counter;
        counter++;
    }

    public Product(
            String name,
            String category,
            double price,
            int amount) {
        this(name, category, price);
        if (amount < 0) this.amount = 0;
        else this.amount = amount;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", category='" + category + '\'' +
                ", price=" + price +
                ", amount=" + amount +
                '}';
    }
}
