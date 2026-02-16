package com.tax.property.transaction.dto;

import com.tax.property.transaction.model.AtoCategory;
import com.tax.property.transaction.model.TransactionType;

import java.time.Instant;
import java.time.LocalDate;

public record TransactionResponse(
        String id,
        String propertyId,
        TransactionType type,
        AtoCategory category,
        Double amount,
        LocalDate date,
        String financialYear,
        String notes,
        Instant createdAt
) {}
