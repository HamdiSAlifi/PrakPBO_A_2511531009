package shop.notify;

import shop.util.Rupiah;

/**
 * Saluran notifikasi via WhatsApp.
 */
public class WhatsAppChannel implements NotificationChannel {
    @Override
    public void send(String recipient, String orderId, long amount) {
        System.out.println("[WA] " + recipient + ": pesanan " + orderId + " sudah dibayar (" + Rupiah.format(amount) + ")");
    }
}