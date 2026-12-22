package com.pluralsight.sneakerdrops.service;

import com.pluralsight.sneakerdrops.models.Sneaker;
import com.pluralsight.sneakerdrops.repository.SneakerRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

// Holds the work on sneakers, so the controller only deals with requests and answers.
// The list is still kept in memory: the Sneaker class now makes the table, and reading rows comes next.
// @Service tells Spring to create one SneakerService (a bean) and hand it to whoever needs it.
@Service
public class SneakerService {
    private final SneakerRepository sneakerRepository;

    public SneakerService(SneakerRepository sneakerRepository) {
        this.sneakerRepository = sneakerRepository;
    }


    public List<Sneaker> getAll() {
        return sneakerRepository.findAll();
    }

    public Sneaker getById(int id) {
        return sneakerRepository.findById(id).orElse(null);

    }

    public List<Sneaker> search(String brand, BigDecimal minPrice,BigDecimal maxPrice,Boolean limited) {
        List<Sneaker> sneakers = sneakerRepository.findAll();
        return sneakers.stream()
                .filter(sneaker -> brand == null || sneaker.getBrand().equalsIgnoreCase(brand))
                .filter(sneaker -> minPrice == null || sneaker.getPrice().compareTo(minPrice) >= 0)
                .filter(sneaker -> maxPrice == null || sneaker.getPrice().compareTo(maxPrice) <= 0)
                .filter(sneaker -> limited == null || sneaker.isLimitedEdition())
                .toList();
    }

    public Sneaker create(Sneaker sneaker) {
        if (sneakerRepository.existsByBrandAndModel(sneaker.getBrand(), sneaker.getModel())) {
            return null;
        }

        sneaker.setSneakerId(0);
        return sneakerRepository.save(sneaker);
    }

    public Sneaker update(int id, Sneaker sneaker) {
        Sneaker existing = sneakerRepository.findById(id).orElse(null);
        if (existing == null) {
            return null;
        }

        existing.setBrand(sneaker.getBrand());
        existing.setLimitedEdition(sneaker.isLimitedEdition());
        existing.setModel(sneaker.getModel());
        existing.setPrice(sneaker.getPrice());
        existing.setReleaseYear(sneaker.getReleaseYear());

        return sneakerRepository.save(existing);

    }

    public boolean delete(int id) {
        if (!sneakerRepository.existsById(id)) {
            return false;
        }

        sneakerRepository.deleteById(id);
        return true;
    }
}