package com.tax.property.financialyear;

import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class FinancialYearUtil {

    public String determineFinancialYear(LocalDate date) {

        int year = date.getYear();

        if (date.getMonthValue() >= 7) {
            return year + "-" + (year + 1);
        } else {
            return (year - 1) + "-" + year;
        }
    }
}
