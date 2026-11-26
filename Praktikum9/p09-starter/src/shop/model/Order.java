package shop.model;

import java.util.ArrayList;
import java.util.List;

/** Pesanan. Versi awal: dibuat dengan constructor lima parameter. */
public class Order {
    private String orderId;
    private Address address;
    private List<Line> lines = new ArrayList<>();
    private String note;
    private boolean giftWrap;
    private boolean express;

    public Order(String orderId, Address address, String note,
            boolean giftWrap, boolean express) {
        this.orderId = orderId;
        this.address = address;
        this.note = note;
        this.giftWrap = giftWrap;
        this.express = express;
    }

    public void addLine(Product product, int quantity) {
        lines.add(new Line(product, quantity));
    }

    public String getOrderId() {
        return orderId;
    }

    public Address getAddress() {
        return address;
    }

    public List<Line> getLines() {
        return lines;
    }

    public String getNote() {
        return note;
    }

    public boolean isGiftWrap() {
        return giftWrap;
    }

    public boolean isExpress() {
        return express;
    }

    /** Satu baris pesanan: produk dan jumlahnya. */
    public record Line(Product product, int quantity) {
    }
}
