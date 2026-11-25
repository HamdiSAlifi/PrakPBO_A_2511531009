package shop.notify;

/**
 * Interface untuk saluran notifikasi (SMS, WhatsApp, Email, dll).
 * Digunakan oleh Notifier untuk mengirim notifikasi melalui multiple channels.
 */
public interface NotificationChannel {
    /**
     * Mengirim notifikasi pembayaran.
     *
     * @param recipient nama penerima
     * @param orderId   ID pesanan
     * @param amount    jumlah yang dibayar (rupiah)
     */
    void send(String recipient, String orderId, long amount);
}