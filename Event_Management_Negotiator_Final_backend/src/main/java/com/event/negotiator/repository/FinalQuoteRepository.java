package com.event.negotiator.repository;

import com.event.negotiator.model.FinalQuote;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface FinalQuoteRepository extends JpaRepository<FinalQuote, String> {
    Optional<FinalQuote> findBySupplierIdAndStatus(String supplierId, String status);
}
