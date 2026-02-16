package com.tax.property.transaction.service;

import com.tax.property.financialyear.FinancialYearUtil;
import com.tax.property.property.repository.PropertyRepository;
import com.tax.property.transaction.dto.TransactionCreateRequest;
import com.tax.property.transaction.dto.TransactionResponse;
import com.tax.property.transaction.model.Transaction;
import com.tax.property.transaction.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final PropertyRepository propertyRepository;
    private final FinancialYearUtil financialYearUtil;

    public TransactionService(TransactionRepository transactionRepository,
                              PropertyRepository propertyRepository,
                              FinancialYearUtil financialYearUtil) {
        this.transactionRepository = transactionRepository;
        this.propertyRepository = propertyRepository;
        this.financialYearUtil = financialYearUtil;
    }

    public TransactionResponse create(String userId, TransactionCreateRequest req) {

        // Ensure property belongs to user
        propertyRepository.findByIdAndUserId(req.propertyId(), userId)
                .orElseThrow(() -> new IllegalArgumentException("Property not found"));

        String fy = financialYearUtil.determineFinancialYear(req.date());

        Transaction tx = Transaction.builder()
                .userId(userId)
                .propertyId(req.propertyId())
                .type(req.type())
                .category(req.category())
                .amount(req.amount())
                .date(req.date())
                .financialYear(fy)
                .notes(req.notes())
                .createdAt(Instant.now())
                .build();

        tx = transactionRepository.save(tx);

        return toResponse(tx);
    }

    public List<TransactionResponse> listByProperty(String userId, String propertyId) {

        propertyRepository.findByIdAndUserId(propertyId, userId)
                .orElseThrow(() -> new IllegalArgumentException("Property not found"));

        return transactionRepository
                .findAllByUserIdAndPropertyIdOrderByDateDesc(userId, propertyId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private TransactionResponse toResponse(Transaction tx) {
        return new TransactionResponse(
                tx.getId(),
                tx.getPropertyId(),
                tx.getType(),
                tx.getCategory(),
                tx.getAmount(),
                tx.getDate(),
                tx.getFinancialYear(),
                tx.getNotes(),
                tx.getCreatedAt()
        );
    }
}
