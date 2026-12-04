package org.example.stats;

import org.example.model.Car;

import java.util.List;

/** Паттерн «Стратегия» (Strategy): взаимозаменяемые алгоритмы обработки данных. */
public interface StatisticsStrategy {
    String getName();

    List<String> calculate(List<Car> cars);
}
