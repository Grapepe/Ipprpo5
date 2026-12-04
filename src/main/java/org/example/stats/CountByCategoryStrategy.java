package org.example.stats;

import org.example.model.Car;
import org.example.model.CarCategory;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class CountByCategoryStrategy implements StatisticsStrategy {
    @Override
    public String getName() {
        return "Группы автомобилей";
    }

    @Override
    public List<String> calculate(List<Car> cars) {
        Map<CarCategory, int[]> groups = new EnumMap<>(CarCategory.class); // [моделей, штук]
        for (Car c : cars) {
            int[] g = groups.computeIfAbsent(c.getCategory(), k -> new int[2]);
            g[0]++;
            g[1] += c.getQuantity();
        }
        List<String> lines = new ArrayList<>();
        groups.forEach((cat, g) ->
                lines.add(cat.getTitle() + ": моделей " + g[0] + ", автомобилей " + g[1]));
        return lines;
    }
}
