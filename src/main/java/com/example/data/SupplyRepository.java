package com.example.data;

import org.springframework.data.jpa.repository.JpaRepository;


// Hoitotarvikkeiden tietotkantakäsittely
public interface SupplyRepository extends JpaRepository<Supply, Long> {

    // Onko kategoriassa tarvikkeita
    boolean existsByCategory_Id( Long categoryId);
}
