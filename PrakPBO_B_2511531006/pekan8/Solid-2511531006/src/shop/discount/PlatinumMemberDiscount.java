package shop.discount;

public class PlatinumMemberDiscount implements DiscountStrategy {
    private final int percent;

    public PlatinumMemberDiscount(int percent) {
        this.percent = percent;
    }

    @Override
    public long calculate(long subtotal) {
        return subtotal * percent / 100;
    }
}
