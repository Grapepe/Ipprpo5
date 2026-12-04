package org.example.pricing;

/** Компонент декоратора: стоимость аренды. */
public interface RentalCost {
    double calculate();

    String describe();
}
