package shop.notify;

import shop.util.Rupiah;

/**
 * Saluran notifikasi via Email.
 */
public class EmailChannel implements NotificationChannel {
    @Override
    public void send(String recipient, String orderId, long amount) {
        System.out.println("[EMAIL] " + recipient + ": pesanan " + orderId + " sudah dibayar (" + Rupiah.format(amount) + ")");
    }
}