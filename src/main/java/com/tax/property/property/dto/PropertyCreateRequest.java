package com.tax.property.property.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.time.LocalDate;

public record PropertyCreateRequest(
        @NotBlank String address,
        @NotNull LocalDate purchaseDate,
        @PositiveOrZero Double purchasePrice,
        @Positive Double ownershipPercentage
) {}
