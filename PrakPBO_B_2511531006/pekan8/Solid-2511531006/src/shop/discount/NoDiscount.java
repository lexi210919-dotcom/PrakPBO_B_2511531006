package shop.discount;

public class NoDiscount implements DiscountStrategy {
    @Override
    public long calculate(long subtotal) {
        return 0;
    }
}
