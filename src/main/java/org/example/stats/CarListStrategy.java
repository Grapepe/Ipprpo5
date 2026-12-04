package org.example.stats;

import org.example.model.Car;

import java.util.List;

public class CarListStrategy implements StatisticsStrategy {
    @Override
    public String getName() {
        return "Перечень автомобилей";
    }

    @Override
    public List<String> calculate(List<Car> cars) {
        return cars.stream().map(Car::toString).toList();
    }
}
