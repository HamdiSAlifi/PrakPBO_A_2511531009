package shop.app;

import check.NimParams;
import shop.config.StoreConfig;
import shop.model.Address;
import shop.model.Customer;
import shop.model.Order;
import shop.model.Product;
import shop.service.InvoicePrinter;
import shop.service.OrderCalculator;
import shop.service.OrderNumberGenerator;
import shop.service.ReorderService;
import shop.service.Rupiah;

/** Program utama toko. */
public class ShopApp {

    public static void main(String[] args) {
        // Admin menaikkan ongkir per kg (nilainya dari NIM Anda)
        StoreConfig adminConfig = StoreConfig.getInstance();
        adminConfig.setShippingPerKg(NimParams.newShippingPerKg());
        System.out.println("Admin: ongkir diubah menjadi "
                + Rupiah.format(adminConfig.getShippingPerKg()) + "/kg");
        System.out.println();

        OrderCalculator calculator = new OrderCalculator();
        InvoicePrinter printer = new InvoicePrinter(calculator);
        OrderNumberGenerator numbers = new OrderNumberGenerator();
        ReorderService reorderService = new ReorderService(printer);

        Product kopi = new Product("Kopi Arabika 250g", 85_000, 300);
        Product teh = new Product("Teh Melati 100g", 25_000, 150);

        // Pelanggan
        Customer budi = new Customer("Budi", "081234567890", null, null, "GOLD");
        Customer sari = new Customer("Sari", "085711112222", "sari@mail.com", "Bukittinggi", "SILVER");
        Customer andi = new Customer("Andi", "081399998888", null, null, null);

        // Pesanan A1: kopi 1, kirim ekspres
        Order a1 = new Order("A1", new Address("Budi", "Padang"), null, false, true);
        a1.addLine(kopi, 1);

        // Pesanan A2: kopi 2 + teh 1, ada catatan, dibungkus kado
        Order a2 = new Order("A2", new Address("Sari", "Bukittinggi"),
                "Tolong jangan dibanting", true, false);
        a2.addLine(kopi, 2);
        a2.addLine(teh, 1);

        // Pesanan A3: teh 8
        Order a3 = new Order("A3", new Address("Andi", "Solok"), null, false, false);
        a3.addLine(teh, 8);

        printer.print(numbers.next(), budi, a1);
        printer.print(numbers.next(), sari, a2);
        printer.print(numbers.next(), andi, a3);

        // Budi memesan ulang pesanan A1
        reorderService.reorder(budi, a1);
    }
}
