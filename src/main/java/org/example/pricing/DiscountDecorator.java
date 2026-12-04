package org.example.pricing;

public class DiscountDecorator extends RentalCostDecorator {
    private final double rate;

    public DiscountDecorator(RentalCost wrapped, double rate) {
        super(wrapped);
        this.rate = rate;
    }

    @Override
    public double calculate() {
        return wrapped.calculate() * (1 - rate);
    }

    @Override
    public String describe() {
        return wrapped.describe() + " − скидка " + Math.round(rate * 100) + "%";
    }
}
