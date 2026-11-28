package shop.service;

import shop.shipping.ShippingRate;

public class RegularRate implements ShippingRate {
    private final long ratePerKg;

    public RegularRate(long ratePerKg) {
        this.ratePerKg = ratePerKg;
    }

    @Override
    public long calculate(int weightGram) {
        if (weightGram <= 0) return 0;
        return ((weightGram + 999) / 1000) * ratePerKg;
    }
}