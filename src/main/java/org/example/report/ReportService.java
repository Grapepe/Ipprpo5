package org.example.report;

import java.util.List;
import java.util.Map;

/** Клиент абстрактной фабрики: не знает, в каком формате строится отчёт. */
public class ReportService {
    private final ReportFactory factory;

    public ReportService(ReportFactory factory) {
        this.factory = factory;
    }

    public String build(String title, Map<String, List<String>> sections) {
        return factory.createHeader().render(title) + factory.createBody().render(sections);
    }
}
