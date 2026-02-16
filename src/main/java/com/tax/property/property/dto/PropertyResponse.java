package com.tax.property.property.dto;

import java.time.Instant;
import java.time.LocalDate;

public record PropertyResponse(
        String id,
        String address,
        LocalDate purchaseDate,
        Double purchasePrice,
        Double ownershipPercentage,
        Instant createdAt
) {}
