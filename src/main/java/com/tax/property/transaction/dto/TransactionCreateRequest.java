package com.tax.property.transaction.dto;

import com.tax.property.transaction.model.AtoCategory;
import com.tax.property.transaction.model.TransactionType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

public record TransactionCreateRequest(
        @NotNull String propertyId,
        @NotNull TransactionType type,
        @NotNull AtoCategory category,
        @Positive Double amount,
        @NotNull LocalDate date,
        String notes
) {}
