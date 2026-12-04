package org.example.model;

/**
 * Автомобиль парка. Создаётся только через Car.builder() — паттерн «Строитель» (Builder).
 */
public class Car {
    private final int id;
    private final String brand;
    private final String model;
    private final CarCategory category;
    private final double pricePerDay;
    private final int quantity;

    private Car(Builder b) {
        this.id = b.id;
        this.brand = b.brand;
        this.model = b.model;
        this.category = b.category;
        this.pricePerDay = b.pricePerDay;
        this.quantity = b.quantity;
    }

    public static Builder builder() {
        return new Builder();
    }

    public int getId() { return id; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public CarCategory getCategory() { return category; }
    public double getPricePerDay() { return pricePerDay; }
    public int getQuantity() { return quantity; }

    public String getFullName() {
        return brand + " " + model;
    }

    @Override
    public String toString() {
        return String.format("#%d %s [%s], %.0f руб./сут., в наличии: %d",
                id, getFullName(), category.getTitle(), pricePerDay, quantity);
    }

    /** Пошаговое конструирование автомобиля с проверкой данных. */
    public static class Builder {
        private int id;
        private String brand;
        private String model;
        private CarCategory category = CarCategory.ECONOMY;
        private double pricePerDay;
        private int quantity = 1;

        public Builder id(int id) { this.id = id; return this; }
        public Builder brand(String brand) { this.brand = brand; return this; }
        public Builder model(String model) { this.model = model; return this; }
        public Builder category(CarCategory category) { this.category = category; return this; }
        public Builder pricePerDay(double pricePerDay) { this.pricePerDay = pricePerDay; return this; }
        public Builder quantity(int quantity) { this.quantity = quantity; return this; }

        public Car build() {
            if (brand == null || brand.isBlank() || model == null || model.isBlank()) {
                throw new IllegalStateException("У автомобиля должны быть марка и модель");
            }
            if (pricePerDay <= 0) {
                throw new IllegalStateException("Цена за сутки должна быть положительной: " + brand + " " + model);
            }
            if (quantity < 0) {
                throw new IllegalStateException("Количество не может быть отрицательным: " + brand + " " + model);
            }
            return new Car(this);
        }
    }
}
