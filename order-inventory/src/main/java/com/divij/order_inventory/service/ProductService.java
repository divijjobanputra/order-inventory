package com.divij.order_inventory.service;

import com.divij.order_inventory.dto.CreateProductRequest;
import com.divij.order_inventory.entity.Product;
import com.divij.order_inventory.exception.ApiException;
import com.divij.order_inventory.repo.ProductRepo;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    private final ProductRepo productRepo;

    public ProductService(ProductRepo productRepo) {
        this.productRepo = productRepo;
    }

    public Product create(CreateProductRequest req) {
        productRepo.findBySku(req.sku).ifPresent(p -> {
            throw new ApiException("SKU already exists");
        });

        Product p = new Product();
        p.setSku(req.sku);
        p.setName(req.name);
        p.setPrice(req.price);
        p.setStock(req.stock);
        return productRepo.save(p);
    }
}
