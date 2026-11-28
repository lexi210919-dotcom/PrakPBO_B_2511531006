package shop.shipping;

public class SameDayRate implements ShippingRate {
    private final long ratePerKg;

    public SameDayRate(long ratePerKg) {
        this.ratePerKg = ratePerKg;
    }

    @Override
    public long calculate(int weightGram) {
        if (weightGram <= 0) return 0;
        return ((weightGram + 999) / 1000) * ratePerKg * 2;
    }
}