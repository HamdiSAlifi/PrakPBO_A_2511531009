package shop.demo;

import shop.model.Voucher;

public class VoucherDemo {

    public static void main(String[] args) {
        System.out.println("=== Voucher Demo ===\n");

        // Voucher SAH: percent 10 (valid: 1-50)
        try {
            Voucher voucherSah = new Voucher.Builder("DISKON10", 10)
                    .minimumPurchase(50_000)
                    .description("Diskon 10% untuk pembelian minimal Rp50.000")
                    .build();
            System.out.println("Voucher SAH dibuat:");
            System.out.println("  Code: " + voucherSah.getCode());
            System.out.println("  Percent: " + voucherSah.getPercent() + "%");
            System.out.println("  Minimum Purchase: Rp" + String.format("%,d", voucherSah.getMinimumPurchase()).replace(',', '.'));
            System.out.println("  Description: " + voucherSah.getDescription());
        } catch (IllegalStateException e) {
            System.out.println("Voucher SAH ditolak: " + e.getMessage());
        }

        System.out.println();

        // Voucher TIDAK SAH: percent 60 (invalid: > 50)
        System.out.println("Mencoba Voucher TIDAK SAH (percent 60)...");
        try {
            new Voucher.Builder("DISKON60", 60).build();
            System.out.println("Voucher TIDAK SAH seharusnya ditolak tapi diterima!");
        } catch (IllegalStateException e) {
            System.out.println("Voucher TIDAK SAH ditolak (seharusnya):");
            System.out.println("  Error: " + e.getMessage());
            System.out.println("  Percent yang dicoba: 60%");
        }

        System.out.println();

        // Voucher TIDAK SAH: percent 0 (invalid: < 1)
        System.out.println("Mencoba Voucher TIDAK SAH (percent 0)...");
        try {
            new Voucher.Builder("DISKON0", 0).build();
            System.out.println("Voucher TIDAK SAH (0%) seharusnya ditolak tapi diterima!");
        } catch (IllegalStateException e) {
            System.out.println("Voucher TIDAK SAH (0%) ditolak (seharusnya):");
            System.out.println("  Error: " + e.getMessage());
            System.out.println("  Percent yang dicoba: 0%");
        }

        System.out.println("\n=== Demo Selesai ===");
    }
}
