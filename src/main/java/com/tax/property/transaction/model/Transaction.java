package com.tax.property.transaction.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "transactions")
public class Transaction {

    @Id
    private String id;

    @Indexed
    private String userId;

    @Indexed
    private String propertyId;

    private TransactionType type;
    private AtoCategory category;

    private Double amount;
    private LocalDate date;

    @Indexed
    private String financialYear;

    private String notes;

    private Instant createdAt;
}
