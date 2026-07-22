package com.event.negotiator.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "chat_messages")
public class ChatMessage {
    @Id
    private String id;

    @Column(name = "session_supplier_id", nullable = false)
    private String sessionSupplierId;

    private String sender; // user or ai

    @Column(length = 2000)
    private String text;

    @Temporal(TemporalType.TIMESTAMP)
    private Date timestamp;

    public ChatMessage() {}

    public ChatMessage(String id, String sessionSupplierId, String sender, String text, Date timestamp) {
        this.id = id;
        this.sessionSupplierId = sessionSupplierId;
        this.sender = sender;
        this.text = text;
        this.timestamp = timestamp;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSessionSupplierId() {
        return sessionSupplierId;
    }

    public void setSessionSupplierId(String sessionSupplierId) {
        this.sessionSupplierId = sessionSupplierId;
    }

    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public Date getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Date timestamp) {
        this.timestamp = timestamp;
    }
}
