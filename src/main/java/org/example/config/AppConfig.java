package org.example.config;

public final class AppConfig {

    private static final class Holder {
        private static final AppConfig INSTANCE = new AppConfig();
    }

    private String dataFile = "data/cars.xml";
    private String loaderType = "dom";     // dom | sax
    private String reportFormat = "text";  // text | html
    private String currency = "USD";
    private double insuranceRate = 0.10;   // +10% за страховку
    private double discountRate = 0.15;    // -15% скидка
    private int discountFromDays = 7;      // скидка от 7 суток

    private AppConfig() {
    }

    public static AppConfig getInstance() {
        return Holder.INSTANCE;
    }

    /** Аргументы командной строки: [dom|sax] [text|html] [путь к xml]. */
    public void applyArgs(String[] args) {
        if (args.length > 0) loaderType = args[0];
        if (args.length > 1) reportFormat = args[1];
        if (args.length > 2) dataFile = args[2];
    }

    public String getDataFile() { return dataFile; }
    public String getLoaderType() { return loaderType; }
    public String getReportFormat() { return reportFormat; }
    public String getCurrency() { return currency; }
    public double getInsuranceRate() { return insuranceRate; }
    public double getDiscountRate() { return discountRate; }
    public int getDiscountFromDays() { return discountFromDays; }
}
