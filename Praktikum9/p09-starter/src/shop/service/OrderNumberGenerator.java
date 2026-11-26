package shop.service;

/** Membuat nomor invoice berurutan: INV-1001, INV-1002, ... */
public class OrderNumberGenerator {
    private int counter = 1000;

    public OrderNumberGenerator() { }

    public String next() {
        counter++;
        return "INV-" + counter;
    }
}
