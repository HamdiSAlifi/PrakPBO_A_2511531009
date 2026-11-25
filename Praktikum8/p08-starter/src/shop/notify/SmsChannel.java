package shop.notify;

import shop.util.Rupiah;

/**
 * Saluran notifikasi via SMS.
 */
public class SmsChannel implements NotificationChannel {
    @Override
    public void send(String recipient, String orderId, long amount) {
        System.out.println("[SMS] " + recipient + ": pesanan " + orderId + " sudah dibayar (" + Rupiah.format(amount) + ")");
    }
}