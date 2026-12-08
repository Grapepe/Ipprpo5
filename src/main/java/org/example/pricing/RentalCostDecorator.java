package org.example.pricing;

public abstract class RentalCostDecorator implements RentalCost
{
    protected final RentalCost wrapped;

    protected RentalCostDecorator(RentalCost wrapped) {
        this.wrapped = wrapped;
    }
}
