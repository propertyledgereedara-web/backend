package com.tax.property.transaction.controller;

import com.tax.property.common.RequestUser;
import com.tax.property.transaction.dto.TransactionCreateRequest;
import com.tax.property.transaction.dto.TransactionResponse;
import com.tax.property.transaction.service.TransactionService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;
    private final RequestUser requestUser;

    public TransactionController(TransactionService transactionService,
                                 RequestUser requestUser) {
        this.transactionService = transactionService;
        this.requestUser = requestUser;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TransactionResponse create(@Valid @RequestBody TransactionCreateRequest req,
                                      HttpServletRequest httpReq) {
        String userId = requestUser.requireUserId(httpReq);
        return transactionService.create(userId, req);
    }

    @GetMapping("/{propertyId}")
    public List<TransactionResponse> list(@PathVariable String propertyId,
                                          HttpServletRequest httpReq) {
        String userId = requestUser.requireUserId(httpReq);
        return transactionService.listByProperty(userId, propertyId);
    }
}
