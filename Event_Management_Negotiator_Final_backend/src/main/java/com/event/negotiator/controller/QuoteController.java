package com.event.negotiator.controller;

import com.event.negotiator.model.FinalQuote;
import com.event.negotiator.service.FinalQuoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/quotes")
public class QuoteController {

    @Autowired
    private FinalQuoteService finalQuoteService;

    @GetMapping
    public List<FinalQuote> getAllQuotes() {
        return finalQuoteService.getAllQuotes();
    }

    @PostMapping
    public ResponseEntity<FinalQuote> createQuoteFromNegotiation(@RequestBody Map<String, Object> body) {
        String supplierId = (String) body.get("supplierId");
        String supplierName = (String) body.get("supplierName");
        String category = (String) body.get("category");
        double originalPrice = Double.parseDouble(body.get("originalPrice").toString());
        double negotiatedPrice = Double.parseDouble(body.get("negotiatedPrice").toString());

        FinalQuote quote = finalQuoteService.createQuoteFromNegotiation(
                supplierId, supplierName, category, originalPrice, negotiatedPrice
        );
        return ResponseEntity.ok(quote);
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Void> updateQuoteStatus(
            @PathVariable String id,
            @RequestBody Map<String, String> body
    ) {
        String status = body.get("status");
        if (status == null || (!status.equals("accepted") && !status.equals("rejected"))) {
            return ResponseEntity.badRequest().build();
        }
        finalQuoteService.updateQuoteStatus(id, status);
        return ResponseEntity.ok().build();
    }
}
