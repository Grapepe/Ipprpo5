package org.example.report;

public class HtmlReportFactory implements ReportFactory {

    @Override
    public ReportHeader createHeader() {
        return title -> "<html><body>\n<h1>" + title + "</h1>\n";
    }

    @Override
    public ReportBody createBody() {
        return sections -> {
            StringBuilder sb = new StringBuilder();
            sections.forEach((name, lines) -> {
                sb.append("<h2>").append(name).append("</h2>\n<ul>\n");
                lines.forEach(l -> sb.append("  <li>").append(l).append("</li>\n"));
                sb.append("</ul>\n");
            });
            return sb.append("</body></html>\n").toString();
        };
    }
}
