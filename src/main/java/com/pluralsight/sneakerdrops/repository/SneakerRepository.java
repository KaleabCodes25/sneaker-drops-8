package com.pluralsight.sneakerdrops.repository;

import com.pluralsight.sneakerdrops.models.Sneaker;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SneakerRepository extends JpaRepository<Sneaker, Integer> {

    List<Sneaker> findByBrand(String brand);

    boolean existsByBrandAndModel(String brand,String model);
}


