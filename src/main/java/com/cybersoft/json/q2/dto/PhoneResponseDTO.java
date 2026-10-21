package com.cybersoft.json.q2.dto;

import com.cybersoft.json.q2.model.PhoneVersion;

import java.math.BigDecimal;
import java.util.List;

public class PhoneResponseDTO {
    private String id;
    private String name;
    private BigDecimal originalPrice;
    private BigDecimal price;
    private double discount;
    private double rating;
    private String thumbnail;
    private List<String> images;
    private List<PhoneVersion> versions;

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<String> getImages() {
        return images;
    }

    public void setImages(List<String> images) {
        this.images = images;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getOriginalPrice() {
        return originalPrice;
    }

    public void setOriginalPrice(BigDecimal originalPrice) {
        this.originalPrice = originalPrice;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public String getThumbnail() {
        return thumbnail;
    }

    public void setThumbnail(String thumbnail) {
        this.thumbnail = thumbnail;
    }

    public List<PhoneVersion> getVersions() {
        return versions;
    }

    public void setVersions(List<PhoneVersion> versions) {
        this.versions = versions;
    }
}
