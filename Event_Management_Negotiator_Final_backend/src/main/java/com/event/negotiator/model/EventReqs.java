package com.event.negotiator.model;

import jakarta.persistence.*;

@Entity
@Table(name = "events")
public class EventReqs {
    @Id
    private String id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String type;

    @Column(nullable = false)
    private String location;

    @Column(nullable = false)
    private String date;

    private int guestsCount;
    private double budget;

    @Column(length = 2000)
    private String requirements;

    @Column(length = 2000)
    private String generatedReqsText;

    public EventReqs() {}

    public EventReqs(String id, String name, String type, String location, String date, int guestsCount, double budget, String requirements, String generatedReqsText) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.location = location;
        this.date = date;
        this.guestsCount = guestsCount;
        this.budget = budget;
        this.requirements = requirements;
        this.generatedReqsText = generatedReqsText;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public int getGuestsCount() {
        return guestsCount;
    }

    public void setGuestsCount(int guestsCount) {
        this.guestsCount = guestsCount;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public String getRequirements() {
        return requirements;
    }

    public void setRequirements(String requirements) {
        this.requirements = requirements;
    }

    public String getGeneratedReqsText() {
        return generatedReqsText;
    }

    public void setGeneratedReqsText(String generatedReqsText) {
        this.generatedReqsText = generatedReqsText;
    }
}
