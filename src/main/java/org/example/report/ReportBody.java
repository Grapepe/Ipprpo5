package org.example.report;

import java.util.List;
import java.util.Map;

public interface ReportBody {
    String render(Map<String, List<String>> sections);
}
