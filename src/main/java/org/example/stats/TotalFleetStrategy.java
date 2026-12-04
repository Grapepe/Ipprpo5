package org.example.stats;

import org.example.model.Car;

import java.util.List;

public class TotalFleetStrategy implements StatisticsStrategy {
    @Override
    public String getName() {
        return "Общая статистика парка";
    }

    @Override
    public List<String> calculate(List<Car> cars) {
        int units = cars.stream().mapToInt(Car::getQuantity).sum();
        double dailyValue = cars.stream().mapToDouble(c -> c.getPricePerDay() * c.getQuantity()).sum();
        return List.of(
                "Моделей в каталоге: " + cars.size(),
                "Всего автомобилей: " + units,
                String.format("Стоимость суток проката всего парка: %.0f руб.", dailyValue));
    }
}
