package org.example.report;

/**
 * Паттерн «Абстрактная фабрика» (Abstract Factory):
 * создаёт согласованное семейство объектов (заголовок + тело) в одном формате отчёта.
 */
public interface ReportFactory {
    ReportHeader createHeader();

    ReportBody createBody();

    static ReportFactory of(String format) {
        return switch (format.toLowerCase()) {
            case "text" -> new TextReportFactory();
            case "html" -> new HtmlReportFactory();
            default -> throw new IllegalArgumentException("Неизвестный формат отчёта: " + format);
        };
    }
}
