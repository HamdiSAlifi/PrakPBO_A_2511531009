package shop.shipping;

/**
 * Implementasi ShippingRate untuk pengiriman same-day (hari yang sama).
 * Tarif per kg diambil dari parameter NIM (8.000 atau 10.000 per kg).
 */
public class SameDayRate implements ShippingRate {
    private final long ratePerKg;

    public SameDayRate(long ratePerKg) {
        this.ratePerKg = ratePerKg;
    }

    @Override
    public long calculate(int totalGrams) {
        if (totalGrams <= 0) {
            return 0;
        }
        int kg = (totalGrams + 999) / 1000; // pembulatan ke atas
        return (long) kg * ratePerKg;
    }
}