package com.uet.lab.task1;

import java.util.List;

public class CsvReportFormatter implements ReportFormatter {

    @Override
    public String formatName() {
        return "CSV";
    }

    @Override
    public String format(List<String> data) {
        return String.join(",", data);
    }
}
