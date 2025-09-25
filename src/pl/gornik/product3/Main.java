package pl.gornik.product3;

public class Main {
    public static void main(String[] args) {
        Product product = new Product(
                "Milk",
                "Diary",
                4.99,
                10);
        product.secondMethod();
    }
}
