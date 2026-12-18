package com.pluralsight.sneakerdrops.repository;

import com.pluralsight.sneakerdrops.models.Sneaker;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;

public interface SneakerRepository extends JpaRepository<Sneaker, Integer> {

    // Finds all sneakers matching a specific brand.
    // SQL: SELECT * FROM sneakers WHERE brand = ?
    List<Sneaker> findByBrand(String brand);

    // Finds all sneakers below a specified price.
    // SQL: SELECT * FROM sneakers WHERE price < ?
    List<Sneaker> findByPriceLessThan(BigDecimal price);

    // Finds all sneakers above a specified price.
    List<Sneaker> findByPriceGreaterThan(BigDecimal price);

    // Finds all sneakers released in a specific year.
    List<Sneaker> findByReleaseYear(int releaseYear);

    // Finds all sneakers that are limited editions.
    List<Sneaker> findByLimitedEditionTrue();

    // Finds sneakers matching both a brand and a maximum price (exclusive).
    List<Sneaker> findByBrandAndPriceLessThan(String brand, BigDecimal price);

    // Spring Data JPA automatically generates queries
    // based on the method names and entity field names.
    // No manual SQL or method body is required.
}