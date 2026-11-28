package shop.notify;

import shop.model.Order;
import shop.util.Rupiah;

public class EmailChannel implements NotificationChannel {

    @Override
    public void send(Order order, long total) {
        System.out.println("[EMAIL] "
                + order.getAddress().getRecipient()
                + ": pesanan "
                + order.getOrderId()
                + " sudah dibayar ("
                + Rupiah.format(total) + ")");
    }
}