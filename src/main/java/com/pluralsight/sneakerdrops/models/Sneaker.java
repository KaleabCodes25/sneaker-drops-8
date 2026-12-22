package com.pluralsight.sneakerdrops.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
@Entity
@Table(name = "sneakers")
public class Sneaker {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "sneaker_id")
    private int sneakerId;

    @NotBlank(message = "A brand is required")
    @Column(name = "brand")
    private String brand;

    @NotBlank(message = "A model is required")
    @Column(name = "model")
    private String model;

    @NotNull(message = "A price is required")
    @Min(value = 0, message = "The price cannot be negative")
    @Column(name = "price")
    private BigDecimal price;

    @Column(name = "release_year")
    private int releaseYear;

    @Column(name = "limitedEdition")
    private boolean limitedEdition;

    public Sneaker() {
    }

    public Sneaker(int sneakerId, String brand, String model, BigDecimal price, int releaseYear, boolean limitedEdition) {
        this.sneakerId = sneakerId;
        this.brand = brand;
        this.model = model;
        this.price = price;
        this.releaseYear = releaseYear;
        this.limitedEdition = limitedEdition;
    }

    public int getSneakerId() {
        return sneakerId;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public boolean isLimitedEdition() {
        return limitedEdition;
    }

    public void setSneakerId(int sneakerId) {
        this.sneakerId = sneakerId;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }

    public void setLimitedEdition(boolean limitedEdition) {
        this.limitedEdition = limitedEdition;
    }
}
