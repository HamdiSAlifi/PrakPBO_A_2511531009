package shop.service;

import shop.model.Order;
import shop.notify.NotificationChannel;

import java.util.List;

/**
 * Mengirim notifikasi pembayaran melalui multiple channels.
 */
public class Notifier {
    private final List<NotificationChannel> channels;

    public Notifier(List<NotificationChannel> channels) {
        this.channels = channels;
    }

    public void notifyPaid(Order order, long amount) {
        String recipient = order.getAddress().getRecipient();
        String orderId = order.getOrderId();
        for (NotificationChannel channel : channels) {
            channel.send(recipient, orderId, amount);
        }
    }
}
