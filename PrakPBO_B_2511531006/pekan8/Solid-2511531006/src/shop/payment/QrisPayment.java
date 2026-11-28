package shop.payment;

import shop.exception.PaymentFailedException;

public class QrisPayment implements PaymentMethod {
    private final long funds;

    public QrisPayment(long funds) {
        this.funds = funds;
    }

    @Override
    public String name() {
        return "QRIS";
    }

    @Override
    public void pay(long amount) throws PaymentFailedException {
        if (funds < amount) {
            throw new PaymentFailedException("Saldo QRIS tidak cukup");
        }
    }
}

