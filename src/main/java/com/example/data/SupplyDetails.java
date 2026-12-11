package com.example.data;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class SupplyDetails {

    // Yksilöllinen tunniste
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Tuotekoodi
    @NotBlank
    private String productCode;

    // Pakkauskoko
    @NotNull
    @Min(1)
    private Integer packageSize;

    // Säilytyspaikka
    @NotBlank
    private String storageLocation;

    // Toimittaja
    @NotBlank
    private String supplier;

    // Lisätiedot
    @Size(max = 255)
    private String description;

    // !:1-relaatio tarvikkeeseen
    @OneToOne
    @JoinColumn(name = "supply_id", unique = true, nullable = false)
    @NotNull
    private Supply supply;



    // Getterit ja setterit


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public Integer getPackageSize() {
        return packageSize;
    }

    public void setPackageSize(Integer packageSize) {
        this.packageSize = packageSize;
    }

    public String getStorageLocation() {
        return storageLocation;
    }

    public void setStorageLocation(String storageLocation) {
        this.storageLocation = storageLocation;
    }

    public String getSupplier() {
        return supplier;
    }

    public void setSupplier(String supplier) {
        this.supplier = supplier;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Supply getSupply() {
        return supply;
    }

    public void setSupply(Supply supply) {
        this.supply = supply;
    }
}
