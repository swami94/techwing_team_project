package com.event.negotiator.service;

import com.event.negotiator.model.Supplier;
import com.event.negotiator.repository.SupplierRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class SupplierService {

    @Autowired
    private SupplierRepository supplierRepository;

    public List<Supplier> getAllSuppliers() {
        return supplierRepository.findAll();
    }

    public Optional<Supplier> getSupplierById(String id) {
        return supplierRepository.findById(id);
    }

    public List<Supplier> filterSuppliers(String category, double minPrice, double maxPrice, double rating, String search) {
        return supplierRepository.findAll().stream()
                .filter(s -> {
                    boolean matchCategory = category == null || category.isEmpty() || s.getCategory().equalsIgnoreCase(category);
                    boolean matchPrice = s.getPrice() >= minPrice && s.getPrice() <= maxPrice;
                    boolean matchRating = s.getRating() >= rating;
                    boolean matchSearch = search == null || search.isEmpty() ||
                            s.getName().toLowerCase().contains(search.toLowerCase()) ||
                            s.getLocation().toLowerCase().contains(search.toLowerCase());
                    return matchCategory && matchPrice && matchRating && matchSearch;
                })
                .collect(Collectors.toList());
    }

    public Supplier saveSupplier(Supplier supplier) {
        return supplierRepository.save(supplier);
    }
}
