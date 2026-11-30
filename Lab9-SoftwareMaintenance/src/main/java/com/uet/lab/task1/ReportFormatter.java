package com.uet.lab.task1;

import java.util.List;

/** Strategy interface: one implementation per report format (fixes Smell 3). */
public interface ReportFormatter {

    /** Format key, e.g. "PDF" or "CSV". */
    String formatName();

    /** Turns the raw data into the formatted report body. */
    String format(List<String> data);
}
