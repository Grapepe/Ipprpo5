package org.example.currency;

/** Адаптируемый класс: «сторонний» сервис курсов с несовместимым интерфейсом (изменять нельзя). */
public class ExternalExchangeService {
    public double fetchRate(String pair) {
        return switch (pair) {
            case "RUB/USD" -> 0.011;
            case "RUB/EUR" -> 0.010;
            default -> throw new IllegalArgumentException("Нет курса для пары " + pair);
        };
    }
}
