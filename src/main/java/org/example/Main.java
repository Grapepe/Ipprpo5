package org.example;

import org.example.config.AppConfig;
import org.example.currency.CurrencyConverter;
import org.example.currency.ExchangeServiceAdapter;
import org.example.currency.ExternalExchangeService;
import org.example.loader.CarLoaderCreator;
import org.example.model.Car;
import org.example.observer.ConsoleLogListener;
import org.example.pricing.BaseRentalCost;
import org.example.pricing.DiscountDecorator;
import org.example.pricing.InsuranceDecorator;
import org.example.pricing.RentalCost;
import org.example.report.ReportFactory;
import org.example.report.ReportService;
import org.example.stats.CarListStrategy;
import org.example.stats.CountByCategoryStrategy;
import org.example.stats.MostExpensiveByCategoryStrategy;
import org.example.stats.StatisticsProcessor;
import org.example.stats.TotalFleetStrategy;

import java.util.List;
import java.util.Map;

public class Main
{

    public static void main(String[] args) {
        AppConfig config = AppConfig.getInstance();
        config.applyArgs(args);

        List<Car> cars = CarLoaderCreator.forType(config.getLoaderType()).loadCars(config.getDataFile());

        StatisticsProcessor processor = new StatisticsProcessor().addListener(new ConsoleLogListener())
                .addStrategy(new CarListStrategy())
                .addStrategy(new TotalFleetStrategy())
                .addStrategy(new CountByCategoryStrategy())
                .addStrategy(new MostExpensiveByCategoryStrategy());

        Map<String, List<String>> sections = processor.process(cars);

        sections.put("Пример расчёта аренды", rentalExample(cars.get(0), 8, config));

        ReportService reports = new ReportService(ReportFactory.of(config.getReportFormat()));
        System.out.println();
        System.out.println(reports.build("Отчёт по автопарку", sections));
    }

    private static List<String> rentalExample(Car car, int days, AppConfig config) {
        RentalCost cost = new BaseRentalCost(car, days);
        cost = new InsuranceDecorator(cost, config.getInsuranceRate());
        if (days >= config.getDiscountFromDays()) {
            cost = new DiscountDecorator(cost, config.getDiscountRate());
        }
        CurrencyConverter converter = new ExchangeServiceAdapter(new ExternalExchangeService());
        double rub = cost.calculate();
        return List.of(
                cost.describe(),
                String.format("Итого: %.0f руб. (≈ %.2f %s)", rub,
                        converter.convertFromRub(rub, config.getCurrency()), config.getCurrency()));
    }
}
