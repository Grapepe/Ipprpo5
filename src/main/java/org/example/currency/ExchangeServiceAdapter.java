package org.example.currency;

/** Паттерн «Адаптер» (Adapter): приводит ExternalExchangeService к интерфейсу CurrencyConverter. */
public class ExchangeServiceAdapter implements CurrencyConverter {
    private final ExternalExchangeService service;

    public ExchangeServiceAdapter(ExternalExchangeService service) {
        this.service = service;
    }

    @Override
    public double convertFromRub(double amountRub, String currency) {
        return amountRub * service.fetchRate("RUB/" + currency);
    }
}
