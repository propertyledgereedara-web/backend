package com.tax.property.transaction.repository;

import com.tax.property.transaction.model.Transaction;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface TransactionRepository extends MongoRepository<Transaction, String> {

    List<Transaction> findAllByUserIdAndPropertyIdAndFinancialYear(
            String userId,
            String propertyId,
            String financialYear
    );

    List<Transaction> findAllByUserIdAndPropertyIdOrderByDateDesc(
            String userId,
            String propertyId
    );
}
