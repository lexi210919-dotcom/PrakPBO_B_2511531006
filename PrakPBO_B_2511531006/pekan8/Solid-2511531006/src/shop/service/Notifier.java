package shop.service;

import java.util.List;
import shop.model.Order;
import shop.notify.NotificationChannel;

public class Notifier {
    private final List<NotificationChannel> channels;

    public Notifier(List<NotificationChannel> channels) {
        this.channels = channels;
    }

    public void send(Order order, long total) {
        for (NotificationChannel channel : channels) {
            channel.send(order, total);
        }
    }
}