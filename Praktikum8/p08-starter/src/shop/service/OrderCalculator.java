package shop.service;

import shop.discount.DiscountStrategy;
import shop.model.Order;
import shop.model.Shippable;
import shop.shipping.ShippingRate;

/**
 * Menghitung tagihan pesanan: subtotal, diskon, ongkir, total.
 * Menggunakan ShippingRate untuk menghitung biaya pengiriman (Strategy pattern).
 */
public class OrderCalculator {
    private final ShippingRate shippingRate;

    public OrderCalculator(ShippingRate shippingRate) {
        this.shippingRate = shippingRate;
    }

    public Bill calculate(Order order, DiscountStrategy discountStrategy) {
        // R1 Menghitung subtotal
        // Pihak yang meminta: bagian keuangan
        long subtotal = 0;
        for (Order.Line line : order.lines()) {
            subtotal += line.total();
        }
        // R2 Menghitung diskon berdasarkan level member
        // Pihak yang meminta: bagian pemasaran
        long discount = discountStrategy.discountFor(subtotal);

        // R3 Menghitung berat dan ongkir
        // Pihak yang meminta: mitra kurir
        int grams = 0;
        for (Order.Line line : order.lines()) {
            if (line.product() instanceof Shippable item) {
                grams += item.getWeightGram() * line.qty();
            }
        }
        long shipping = shippingRate.calculate(grams);

        // R4 Menghitung total pembayaran
        // Pihak yang meminta: bagian keuangan
        long total = subtotal - discount + shipping;

        return new Bill(subtotal, discount, shipping, total);
    }
}
