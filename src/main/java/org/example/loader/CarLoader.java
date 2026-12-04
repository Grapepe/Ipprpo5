package org.example.loader;

import org.example.model.Car;

import java.util.List;

/** Продукт фабричного метода: загрузчик автомобилей из XML. */
public interface CarLoader {
    List<Car> load(String path);
}
