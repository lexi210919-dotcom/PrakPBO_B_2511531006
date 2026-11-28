
package shop.testdouble;

import shop.exception.PaymentFailedException;
import shop.payment.PaymentMethod;

public class FakePaymentMethod implements PaymentMethod {

    private long lastAmount;
    private int paymentCount;

    public FakePaymentMethod() {
    }

    @Override
    public String name() {
        return "Fake Payment";
    }

    @Override
    public void pay(long amount) throws PaymentFailedException {
        lastAmount = amount;
        paymentCount++;
    }

    public long getLastAmount() {
        return lastAmount;
    }

    public int getPaymentCount() {
        return paymentCount;
    }
}


