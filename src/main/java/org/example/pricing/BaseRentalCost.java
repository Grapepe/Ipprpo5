package org.example.pricing;

import org.example.model.Car;

public class BaseRentalCost implements RentalCost {
    private final Car car;
    private final int days;

    public BaseRentalCost(Car car, int days)
    {
        this.car = car;
        this.days = days;
    }

    @Override
    public double calculate() {
        return car.getPricePerDay() * days;
    }

    @Override
    public String describe() {
        return car.getFullName() + " на " + days + " сут.";
    }
}
