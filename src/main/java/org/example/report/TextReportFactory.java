package org.example.report;

public class TextReportFactory implements ReportFactory {

    @Override
    public ReportHeader createHeader() {
        return title -> "==== " + title.toUpperCase() + " ====\n";
    }

    @Override
    public ReportBody createBody() {
        return sections -> {
            StringBuilder sb = new StringBuilder();
            sections.forEach((name, lines) -> {
                sb.append("\n--- ").append(name).append(" ---\n");
                lines.forEach(l -> sb.append("  ").append(l).append('\n'));
            });
            return sb.toString();
        };
    }
}
