package com.event.negotiator.controller;

import com.event.negotiator.model.Supplier;
import com.event.negotiator.service.SupplierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/suppliers")
public class SupplierController {

    @Autowired
    private SupplierService supplierService;

    @GetMapping
    public List<Supplier> getAllSuppliers() {
        return supplierService.getAllSuppliers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Supplier> getSupplierById(@PathVariable String id) {
        Optional<Supplier> supplierOpt = supplierService.getSupplierById(id);
        return supplierOpt.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/filter")
    public List<Supplier> filterSuppliers(
            @RequestParam(required = false) String category,
            @RequestParam(defaultValue = "0") double minPrice,
            @RequestParam(defaultValue = "10000000") double maxPrice,
            @RequestParam(defaultValue = "0") double rating,
            @RequestParam(required = false) String search
    ) {
        return supplierService.filterSuppliers(category, minPrice, maxPrice, rating, search);
    }
}
