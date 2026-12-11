package com.example.data;

import org.springframework.data.jpa.repository.JpaRepository;

// Käsittely tietokannassa
public interface CategoryRepository extends JpaRepository<Category, Long> {
}
