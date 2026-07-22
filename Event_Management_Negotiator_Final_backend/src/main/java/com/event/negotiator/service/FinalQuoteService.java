package com.event.negotiator.service;

import com.event.negotiator.model.FinalQuote;
import com.event.negotiator.repository.FinalQuoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class FinalQuoteService {

    @Autowired
    private FinalQuoteRepository finalQuoteRepository;

    public List<FinalQuote> getAllQuotes() {
        return finalQuoteRepository.findAll();
    }

    public FinalQuote createQuoteFromNegotiation(
            String supplierId,
            String supplierName,
            String category,
            double originalPrice,
            double negotiatedPrice
    ) {
        Optional<FinalQuote> existingOpt = finalQuoteRepository.findBySupplierIdAndStatus(supplierId, "pending");
        if (existingOpt.isPresent()) {
            FinalQuote existing = existingOpt.get();
            existing.setNegotiatedPrice(negotiatedPrice);
            existing.setSavings(originalPrice - negotiatedPrice);
            existing.setGst(Math.round(negotiatedPrice * 0.18));
            existing.setGrandTotal(negotiatedPrice + existing.getGst());
            return finalQuoteRepository.save(existing);
        }

        double savings = originalPrice - negotiatedPrice;
        double gst = Math.round(negotiatedPrice * 0.18);
        double grandTotal = negotiatedPrice + gst;

        FinalQuote newQuote = new FinalQuote(
                "q" + (finalQuoteRepository.count() + 1),
                supplierId,
                supplierName,
                category,
                originalPrice,
                negotiatedPrice,
                savings,
                gst,
                grandTotal,
                "pending",
                LocalDate.now().toString()
        );

        return finalQuoteRepository.save(newQuote);
    }

    public void updateQuoteStatus(String quoteId, String status) {
        Optional<FinalQuote> quoteOpt = finalQuoteRepository.findById(quoteId);
        if (quoteOpt.isPresent()) {
            FinalQuote quote = quoteOpt.get();
            quote.setStatus(status);
            finalQuoteRepository.save(quote);
        }
    }
}
