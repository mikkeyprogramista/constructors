package pl.gornik.product1;

public class Main {
    public static void main(String[] args) {
        Product product = new Product(
                "Sword",
                "Toy",
                29.99,
                5);
        System.out.println(product);

        Product secondProduct = new Product();
        System.out.println(secondProduct);
    }
}
