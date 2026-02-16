package com.tax.property.report.dto;

import com.tax.property.transaction.model.AtoCategory;

import java.util.Map;

public record TaxSummaryResponse(
        String propertyId,
        String financialYear,
        double incomeTotal,
        double expenseTotal,
        double netPosition,
        Map<AtoCategory, Double> expenseBreakdown
) {}
