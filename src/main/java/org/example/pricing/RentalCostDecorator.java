package org.example.pricing;

/** Паттерн «Декоратор» (Decorator): динамически добавляет надбавки и скидки к стоимости. */
public abstract class RentalCostDecorator implements RentalCost {
    protected final RentalCost wrapped;

    protected RentalCostDecorator(RentalCost wrapped) {
        this.wrapped = wrapped;
    }
}
