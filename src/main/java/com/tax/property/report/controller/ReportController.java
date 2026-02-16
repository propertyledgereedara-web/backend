package com.tax.property.report.controller;

import com.tax.property.common.RequestUser;
import com.tax.property.report.dto.TaxSummaryResponse;
import com.tax.property.report.service.ReportService;
import com.tax.property.transaction.model.AtoCategory;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;
    private final RequestUser requestUser;

    public ReportController(ReportService reportService, RequestUser requestUser) {
        this.reportService = reportService;
        this.requestUser = requestUser;
    }

    // JSON summary (frontend uses this)
    @GetMapping("/{propertyId}/{financialYear}")
    public TaxSummaryResponse taxSummary(@PathVariable String propertyId,
                                         @PathVariable String financialYear,
                                         HttpServletRequest httpReq) {
        String userId = requestUser.requireUserId(httpReq);
        return reportService.taxSummary(userId, propertyId, financialYear);
    }

    // CSV export (accountant-friendly)
    @GetMapping("/{propertyId}/{financialYear}/csv")
    public ResponseEntity<byte[]> taxSummaryCsv(@PathVariable String propertyId,
                                               @PathVariable String financialYear,
                                               HttpServletRequest httpReq) {

        String userId = requestUser.requireUserId(httpReq);
        TaxSummaryResponse summary = reportService.taxSummary(userId, propertyId, financialYear);

        String breakdownLines = summary.expenseBreakdown().entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .map(e -> e.getKey().name() + "," + e.getValue())
                .collect(Collectors.joining("\n"));

        String csv =
                "propertyId,financialYear,incomeTotal,expenseTotal,netPosition\n" +
                summary.propertyId() + "," + summary.financialYear() + "," +
                summary.incomeTotal() + "," + summary.expenseTotal() + "," + summary.netPosition() + "\n\n" +
                "expenseCategory,amount\n" +
                breakdownLines + "\n";

        byte[] bytes = csv.getBytes(StandardCharsets.UTF_8);

        String filename = "tax-summary-" + propertyId + "-" + financialYear + ".csv";

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"")
                .contentType(new MediaType("text", "csv"))
                .body(bytes);
    }
}
