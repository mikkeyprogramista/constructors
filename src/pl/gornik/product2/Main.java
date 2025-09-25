package pl.gornik.product2;

public class Main {
    public static void main(String[] args) {
        Product product = new Product("Butter", "Dairy", 4.99, 10);
        System.out.println(product);

        Product secondProduct = new Product(product);
        System.out.println(secondProduct);
    }
}
