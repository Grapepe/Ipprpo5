package org.example.stats;

import org.example.model.Car;
import org.example.observer.ProcessingListener;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Контекст «Стратегии» и субъект «Наблюдателя»:
 * применяет набор стратегий к данным и уведомляет слушателей.
 */
public class StatisticsProcessor {
    private final List<StatisticsStrategy> strategies = new ArrayList<>();
    private final List<ProcessingListener> listeners = new ArrayList<>();

    public StatisticsProcessor addStrategy(StatisticsStrategy strategy) {
        strategies.add(strategy);
        return this;
    }

    public StatisticsProcessor addListener(ProcessingListener listener) {
        listeners.add(listener);
        return this;
    }

    public Map<String, List<String>> process(List<Car> cars) {
        Map<String, List<String>> result = new LinkedHashMap<>();
        for (StatisticsStrategy s : strategies) {
            List<String> lines = s.calculate(cars);
            result.put(s.getName(), lines);
            listeners.forEach(l -> l.onStrategyCompleted(s.getName(), lines.size()));
        }
        return result;
    }
}
