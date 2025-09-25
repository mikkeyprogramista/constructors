package pl.gornik.product;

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

        Product2 product2 = new Product2("Butter", "Dairy", 4.99, 10);
        System.out.println(product2);

        Product2 secondProduct2 = new Product2(product2);
        System.out.println(secondProduct2);
    }
}
