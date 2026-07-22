package com.event.negotiator.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "chat_sessions")
public class ChatSession {
    @Id
    private String supplierId;

    private String supplierName;
    private String supplierCategory;
    private double currentNegotiatedPrice;
    private double originalPrice;
    private boolean isCompleted;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
    @JoinColumn(name = "session_supplier_id")
    private List<ChatMessage> messages = new ArrayList<>();

    public ChatSession() {}

    public ChatSession(String supplierId, String supplierName, String supplierCategory, double currentNegotiatedPrice, double originalPrice, boolean isCompleted, List<ChatMessage> messages) {
        this.supplierId = supplierId;
        this.supplierName = supplierName;
        this.supplierCategory = supplierCategory;
        this.currentNegotiatedPrice = currentNegotiatedPrice;
        this.originalPrice = originalPrice;
        this.isCompleted = isCompleted;
        this.messages = messages;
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

    public double getCurrentNegotiatedPrice() {
        return currentNegotiatedPrice;
    }

    public void setCurrentNegotiatedPrice(double currentNegotiatedPrice) {
        this.currentNegotiatedPrice = currentNegotiatedPrice;
    }

    public double getOriginalPrice() {
        return originalPrice;
    }

    public void setOriginalPrice(double originalPrice) {
        this.originalPrice = originalPrice;
    }

    public boolean getIsCompleted() { // matches standard serialisation / typescript naming
        return isCompleted;
    }

    public void setIsCompleted(boolean completed) {
        isCompleted = completed;
    }

    public List<ChatMessage> getMessages() {
        return messages;
    }

    public void setMessages(List<ChatMessage> messages) {
        this.messages = messages;
    }
}
