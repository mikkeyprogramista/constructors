package pl.gornik.product4;

public class Main {
    public static void main(String[] args) {
        Product product1 = new Product(
                "Milk",
                "Diary",
                4.99,
                10);
        System.out.println(product1);

        Product product2 = new Product(
                "Cheese",
                "Diary",
                2.99,
                15);
        System.out.println(product2);

        Product product3 = new Product(
                "Beef",
                "Meat",
                9.99,
                5);
        System.out.println(product3);

        Product product4 = new Product(
                "Apple",
                "Fruit",
                -1.99,
                20);
        System.out.println(product4);

        Product product5 = new Product(
                "Ser",
                "Diary",
                -1.99,
                20);
        System.out.println(product5);

        Product product6 = new Product(
                "Cuierki",
                "Sweets",
                -1.99,
                20);
        System.out.println(product6);
    }
}
