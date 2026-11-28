package shop.service;

import shop.model.Order;
import shop.model.Shippable;
import shop.discount.DiscountStrategy;
import shop.shipping.ShippingRate;

public class OrderCalculator {
    private final ShippingRate shippingRate;

    public OrderCalculator(ShippingRate shippingRate) {
        this.shippingRate = shippingRate;
    }

    public Bill calculate(Order order, DiscountStrategy discountStrategy) {
        long subtotal = 0;

        for (Order.Line line : order.lines()) {
            subtotal += line.total();
        }

        long discount = discountStrategy.calculate(subtotal);

        int grams = 0;
        for (Order.Line line : order.lines()) {
            if (line.product() instanceof Shippable shippable) {
                grams += shippable.getWeightGram() * line.qty();
            }
        }

        long shipping = shippingRate.calculate(grams);
        long total = subtotal - discount + shipping;

        return new Bill(subtotal, discount, shipping, total);
    }
}
