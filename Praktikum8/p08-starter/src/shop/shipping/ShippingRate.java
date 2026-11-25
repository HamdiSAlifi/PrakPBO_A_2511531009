package shop.shipping;

/**
 * Strategi penghitungan biaya pengiriman.
 * Digunakan oleh OrderCalculator untuk menghitung ongkir tanpa hard-code tarif.
 */
public interface ShippingRate {
    /**
     * Menghitung biaya pengiriman berdasarkan berat total dalam gram.
     *
     * @param totalGrams total berat produk fisik dalam gram
     * @return biaya pengiriman dalam rupiah
     */
    long calculate(int totalGrams);
}