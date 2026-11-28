
package shop.testdouble;

import java.util.List;

import shop.discount.NoDiscount;
import shop.exception.PaymentFailedException;
import shop.model.Address;
import shop.model.Order;
import shop.model.PhysicalProduct;
import shop.notify.SmsChannel;
import shop.service.CheckoutService;
import shop.service.InvoicePrinter;
import shop.service.Notifier;
import shop.service.OrderCalculator;
import shop.service.RegularRate;

public class FakeCheckoutDemo {

    public static void main(String[] args) throws PaymentFailedException {

        CheckoutService checkout = new CheckoutService(
                new OrderCalculator(new RegularRate(10_000)),
                new InvoicePrinter(),
                new Notifier(List.of(new SmsChannel()))
        );

        Order order = new Order("TEST-1",
                new Address("Penguji", "Lab"))
                .add(new PhysicalProduct(
                        "KOPI", "Kopi Gayo 250g", 85_000, 300), 1);

        FakePaymentMethod fake = new FakePaymentMethod();

        long paid = checkout.checkout(order, new NoDiscount(), fake);

        System.out.println("Fake menerima " + fake.getLastAmount()
                + ", dipanggil " + fake.getPaymentCount() + " kali");

        boolean ok = paid == 95_000
                && fake.getLastAmount() == 95_000
                && fake.getPaymentCount() == 1;

        System.out.println("Sesuai harapan (95000, 1 kali)? " + ok);
    }
}
