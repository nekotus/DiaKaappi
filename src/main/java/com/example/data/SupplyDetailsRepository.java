package com.example.data;

import org.springframework.data.jpa.repository.JpaRepository;

// Lisätietojen käsittely
public interface SupplyDetailsRepository extends JpaRepository<SupplyDetails, Long> {


    // Onko tarvikkeilla jo tietoja
    boolean existsBySupply_Id(Long supplyId);

}
