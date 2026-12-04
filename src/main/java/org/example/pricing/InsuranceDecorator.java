package org.example.pricing;

public class InsuranceDecorator extends RentalCostDecorator {
    private final double rate;

    public InsuranceDecorator(RentalCost wrapped, double rate) {
        super(wrapped);
        this.rate = rate;
    }

    @Override
    public double calculate() {
        return wrapped.calculate() * (1 + rate);
    }

    @Override
    public String describe() {
        return wrapped.describe() + " + страховка";
    }
}
