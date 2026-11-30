package com.uet.lab.task1;

import java.util.List;

public class PdfReportFormatter implements ReportFormatter {

    @Override
    public String formatName() {
        return "PDF";
    }

    @Override
    public String format(List<String> data) {
        return String.join(",", data); // Smell 1 fixed: no String += in a loop
    }
}
