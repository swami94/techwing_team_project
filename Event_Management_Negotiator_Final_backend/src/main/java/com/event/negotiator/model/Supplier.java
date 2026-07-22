package com.event.negotiator.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "suppliers")
public class Supplier {
    @Id
    private String id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String category;

    private double rating;
    private double price;
    private String location;

    @Column(length = 1000)
    private String image;

    @Column(length = 2000)
    private String description;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "supplier_facilities", joinColumns = @JoinColumn(name = "supplier_id"))
    @Column(name = "facility")
    private List<String> facilities;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "supplier_gallery", joinColumns = @JoinColumn(name = "supplier_id"))
    @Column(name = "image_url")
    private List<String> gallery;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "supplier_reviews", joinColumns = @JoinColumn(name = "supplier_id"))
    private List<Review> reviews;

    public Supplier() {}

    public Supplier(String id, String name, String category, double rating, double price, String location, String image, String description, List<String> facilities, List<String> gallery, List<Review> reviews) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.rating = rating;
        this.price = price;
        this.location = location;
        this.image = image;
        this.description = description;
        this.facilities = facilities;
        this.gallery = gallery;
        this.reviews = reviews;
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

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<String> getFacilities() {
        return facilities;
    }

    public void setFacilities(List<String> facilities) {
        this.facilities = facilities;
    }

    public List<String> getGallery() {
        return gallery;
    }

    public void setGallery(List<String> gallery) {
        this.gallery = gallery;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }
}
