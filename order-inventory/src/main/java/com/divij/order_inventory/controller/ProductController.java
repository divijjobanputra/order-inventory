package com.divij.order_inventory.controller;

import com.divij.order_inventory.dto.CreateProductRequest;
import com.divij.order_inventory.entity.Product;
import com.divij.order_inventory.repo.ProductRepo;
import com.divij.order_inventory.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;
    private final ProductRepo productRepo;

    public ProductController(ProductService productService, ProductRepo productRepo) {
        this.productService = productService;
        this.productRepo = productRepo;
    }

    @PostMapping
    public Product create(@Valid @RequestBody CreateProductRequest req) {
        return productService.create(req);
    }

    @GetMapping
    public List<Product> list() {
        return productRepo.findAll();
    }
}
