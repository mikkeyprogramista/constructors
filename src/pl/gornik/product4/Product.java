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
        this.name = getCorrectName(name);
        this.category = category;
        this.price = getValidPrice(price);
        this.id = counter;
        counter++;
    }

    public Product(
            String name,
            String category,
            double price,
            int amount) {
        this(name, category, price);
        this.amount = getValidAmount(amount);
    }

    private String getCorrectName(String name) {
        String result = name;
        if (name.length() > 5) return name.substring(0, 5);
        else if (name.length() < 5) {
            for (int i = 0; i < 5 - name.length(); i++) {
                result += "x";
            }
            return result;
        }
        else return result;
    }

    private double getValidPrice(double price) {
        if (price < 0) return 0.00;
        else return price;
    }

    private int getValidAmount(int amount) {
        if (amount < 0) return 0;
        else return amount;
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
