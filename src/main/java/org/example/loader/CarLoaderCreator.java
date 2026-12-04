package org.example.loader;

import org.example.model.Car;

import java.util.List;

/**
 * Паттерн «Фабричный метод» (Factory Method).
 * Creator: общий код загрузки, а какой именно парсер создавать — решают наследники.
 */
public abstract class CarLoaderCreator {

    /** Фабричный метод. */
    protected abstract CarLoader createLoader();

    public List<Car> loadCars(String path) {
        return createLoader().load(path);
    }

    public static CarLoaderCreator forType(String type) {
        return switch (type.toLowerCase()) {
            case "dom" -> new DomLoaderCreator();
            case "sax" -> new SaxLoaderCreator();
            default -> throw new IllegalArgumentException("Неизвестный тип загрузчика: " + type);
        };
    }

    public static class DomLoaderCreator extends CarLoaderCreator {
        @Override
        protected CarLoader createLoader() {
            return new DomCarLoader();
        }
    }

    public static class SaxLoaderCreator extends CarLoaderCreator {
        @Override
        protected CarLoader createLoader() {
            return new SaxCarLoader();
        }
    }
}
