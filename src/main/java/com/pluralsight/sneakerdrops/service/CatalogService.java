package com.pluralsight.sneakerdrops.service;

import com.pluralsight.sneakerdrops.models.Catalog;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class CatalogService {
    private final SneakerService sneakerService;
    private final BrandService brandService;


    @Autowired
    public CatalogService(SneakerService sneakerService, BrandService brandService) {
        this.sneakerService = sneakerService;
        this.brandService = brandService;
    }

    public Catalog getCatalog(){
        return new Catalog(sneakerService.getAll(),brandService.getAll());
    }
}
