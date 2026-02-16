package com.tax.property.report.service;

import com.tax.property.property.repository.PropertyRepository;
import com.tax.property.report.dto.TaxSummaryResponse;
import com.tax.property.transaction.model.AtoCategory;
import com.tax.property.transaction.model.TransactionType;
import com.tax.property.transaction.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.EnumMap;
import java.util.Map;

@Service
public class ReportService {

    private final TransactionRepository transactionRepository;
    private final PropertyRepository propertyRepository;

    public ReportService(TransactionRepository transactionRepository,
                         PropertyRepository propertyRepository) {
        this.transactionRepository = transactionRepository;
        this.propertyRepository = propertyRepository;
    }

    public TaxSummaryResponse taxSummary(String userId, String propertyId, String financialYear) {

        // Ensure property belongs to user
        propertyRepository.findByIdAndUserId(propertyId, userId)
                .orElseThrow(() -> new IllegalArgumentException("Property not found"));

        var txns = transactionRepository.findAllByUserIdAndPropertyIdAndFinancialYear(
                userId, propertyId, financialYear
        );

        double incomeTotal = txns.stream()
                .filter(t -> t.getType() == TransactionType.INCOME)
                .mapToDouble(t -> t.getAmount() == null ? 0.0 : t.getAmount())
                .sum();

        double expenseTotal = txns.stream()
                .filter(t -> t.getType() == TransactionType.EXPENSE)
                .mapToDouble(t -> t.getAmount() == null ? 0.0 : t.getAmount())
                .sum();

        Map<AtoCategory, Double> expenseBreakdown = new EnumMap<>(AtoCategory.class);
        txns.stream()
                .filter(t -> t.getType() == TransactionType.EXPENSE)
                .forEach(t -> {
                    AtoCategory cat = t.getCategory() == null ? AtoCategory.OTHER : t.getCategory();
                    double amt = t.getAmount() == null ? 0.0 : t.getAmount();
                    expenseBreakdown.merge(cat, amt, Double::sum);
                });

        double net = incomeTotal - expenseTotal;

        return new TaxSummaryResponse(
                propertyId,
                financialYear,
                round2(incomeTotal),
                round2(expenseTotal),
                round2(net),
                expenseBreakdown
        );
    }

    private double round2(double v) {
        return Math.round(v * 100.0) / 100.0;
    }
}
