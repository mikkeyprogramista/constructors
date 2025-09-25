package pl.gornik.ex1;

public class Main {
    public static void main(String[] args) {
        Toy toy1 = new Toy("Samochód", "Ferrari", true);
        System.out.println(toy1);

        Toy toy2 = new Toy("Miecz", "Średniowiecze", 7, false, 3);
        System.out.println(toy2);
    }
}
