package org.example.config;

public final class AppConfig
{

    private static final class Holder
    {
        private static final AppConfig INSTANCE = new AppConfig();
    }

    private String dataFile = "data/cars.xml";
    private String loaderType = "sax";
    private String reportFormat = "text";
    private String currency = "USD";
    private double insuranceRate = 0.10;
    private double discountRate = 0.15;
    private int discountFromDays = 7;

    private AppConfig() {}

    public static AppConfig getInstance() {
        return Holder.INSTANCE;
    }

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
