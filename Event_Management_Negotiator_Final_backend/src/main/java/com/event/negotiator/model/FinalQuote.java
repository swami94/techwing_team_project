package com.event.negotiator.model;

import jakarta.persistence.*;

@Entity
@Table(name = "quotes")
public class FinalQuote {
    @Id
    private String id;

    @Column(nullable = false)
    private String supplierId;

    @Column(nullable = false)
    private String supplierName;

    @Column(nullable = false)
    private String supplierCategory;

    private double originalPrice;
    private double negotiatedPrice;
    private double savings;
    private double gst;
    private double grandTotal;

    @Column(nullable = false)
    private String status; // pending, accepted, rejected

    @Column(nullable = false)
    private String date;

    public FinalQuote() {}

    public FinalQuote(String id, String supplierId, String supplierName, String supplierCategory, double originalPrice, double negotiatedPrice, double savings, double gst, double grandTotal, String status, String date) {
        this.id = id;
        this.supplierId = supplierId;
        this.supplierName = supplierName;
        this.supplierCategory = supplierCategory;
        this.originalPrice = originalPrice;
        this.negotiatedPrice = negotiatedPrice;
        this.savings = savings;
        this.gst = gst;
        this.grandTotal = grandTotal;
        this.status = status;
        this.date = date;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(String supplierId) {
        this.supplierId = supplierId;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    public String getSupplierCategory() {
        return supplierCategory;
    }

    public void setSupplierCategory(String supplierCategory) {
        this.supplierCategory = supplierCategory;
    }

    public double getOriginalPrice() {
        return originalPrice;
    }

    public void setOriginalPrice(double originalPrice) {
        this.originalPrice = originalPrice;
    }

    public double getNegotiatedPrice() {
        return negotiatedPrice;
    }

    public void setNegotiatedPrice(double negotiatedPrice) {
        this.negotiatedPrice = negotiatedPrice;
    }

    public double getSavings() {
        return savings;
    }

    public void setSavings(double savings) {
        this.savings = savings;
    }

    public double getGst() {
        return gst;
    }

    public void setGst(double gst) {
        this.gst = gst;
    }

    public double getGrandTotal() {
        return grandTotal;
    }

    public void setGrandTotal(double grandTotal) {
        this.grandTotal = grandTotal;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}
