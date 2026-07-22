package com.event.negotiator.model;

import jakarta.persistence.Embeddable;

@Embeddable
public class Review {
    private String author;
    private int rating;
    private String comment;
    private String date;

    public Review() {}

    public Review(String author, int rating, String comment, String date) {
        this.author = author;
        this.rating = rating;
        this.comment = comment;
        this.date = date;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}
