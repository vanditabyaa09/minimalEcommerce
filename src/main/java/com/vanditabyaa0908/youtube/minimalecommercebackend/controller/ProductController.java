package com.vanditabyaa0908.youtube.minimalecommercebackend.controller;

import com.vanditabyaa0908.youtube.minimalecommercebackend.model.Product;
import com.vanditabyaa0908.youtube.minimalecommercebackend.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public Product create(@RequestBody Product product) {
        return productService.create(product);
    }

    @GetMapping
    public List<Product> getAll() {
        return productService.getAll();
    }
}