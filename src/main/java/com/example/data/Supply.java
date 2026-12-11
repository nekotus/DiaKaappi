package com.example.data;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

// Hoitotarvikkeita kuvaava entiteetti
@Entity
public class Supply {

    // Hoitotarvikkeen tunniste
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Hoitotarvikkeen nimi
    @NotBlank
    private String name;

    // Hoitotarvikkeen valmistaja
    @NotBlank
    private String manufacturer;

    // Hoitotarvikkeiden jäljellä oleva määrä
    @NotNull
    @Min(0)
    private Integer quantity;

    // Hoitotarvikkeiden haluttu vähimmäismäärä
    @NotNull
    @Min(0)
    private Integer minimumQuantity;

    // Hoitotarvikkeen viimeinen käyttöpäivä
    private LocalDate expirationDate;

    // Hoitotarvikkeen tilauspäivä
    @NotNull
    private LocalDate orderDate;

    // Hoitotarvikkeen saapumispäivä
    private LocalDate receivedDate;


    // Useampi hoitotarvike voi kuulua samaan aktegoriaan
    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;


    // Getteri ja setterit


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Integer getMinimumQuantity() {
        return minimumQuantity;
    }

    public void setMinimumQuantity(Integer minimumQuantity) {
        this.minimumQuantity = minimumQuantity;
    }

    public LocalDate getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(LocalDate expirationDate) {
        this.expirationDate = expirationDate;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }

    public LocalDate getReceivedDate() {
        return receivedDate;
    }

    public void setReceivedDate(LocalDate receivedDate) {
        this.receivedDate = receivedDate;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }
}