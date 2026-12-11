package com.example.data;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

// Tarvikkeiden kategoriat
@Entity
public class Category {

    // Tunniste
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Kategorian nimi
    @NotBlank
    private String name;

    // Kuvaus
    @NotBlank
    @Size(max = 255)
    private String description;

    // Lyhyt nimi
    @NotBlank
    @Size(max = 20)
    private String shortName;

    // TUnnusväri
    @NotBlank
    private String color;

    // Näyttöjärjestys
    @NotNull
    @Min(1)
    private Integer displayOrder;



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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getShortName() {
        return shortName;
    }

    public void setShortName(String shortName) {
        this.shortName = shortName;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Integer getDisplayOrder() {
        return displayOrder;
    }

    public void setDisplayOrder(Integer displayOrder) {
        this.displayOrder = displayOrder;
    }
}
