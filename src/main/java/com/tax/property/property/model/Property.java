package com.tax.property.property.model;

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
@Document(collection = "properties")
public class Property {

    @Id
    private String id;

    @Indexed
    private String userId;

    private String address;

    private LocalDate purchaseDate;
    private Double purchasePrice;
    private Double ownershipPercentage; // 0-100

    private Instant createdAt;
}
