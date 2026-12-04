package org.example.stats;

import org.example.model.Car;
import org.example.model.CarCategory;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class MostExpensiveByCategoryStrategy implements StatisticsStrategy {
    @Override
    public String getName() {
        return "Самые дорогие автомобили в группах";
    }

    @Override
    public List<String> calculate(List<Car> cars) {
        Map<CarCategory, Car> best = new EnumMap<>(CarCategory.class);
        for (Car c : cars) {
            best.merge(c.getCategory(), c, (a, b) -> a.getPricePerDay() >= b.getPricePerDay() ? a : b);
        }
        List<String> lines = new ArrayList<>();
        best.forEach((cat, c) -> lines.add(String.format("%s: %s — %.0f руб./сут., в наличии: %d",
                cat.getTitle(), c.getFullName(), c.getPricePerDay(), c.getQuantity())));
        return lines;
    }
}
