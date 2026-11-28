package shop.discount;

public interface DiscountStrategy {
    long calculate(long subtotal);
}
