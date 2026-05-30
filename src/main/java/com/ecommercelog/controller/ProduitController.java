package com.ecommercelog.controller;

import com.ecommercelog.model.Product;
import com.ecommercelog.sevice.ProduitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProduitController {

    @Autowired
    private ProduitService produitService;


    @GetMapping
    public List<Product> getAll() {
        return produitService.getAllProducts();
    }


    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id) {
        return produitService.getProductById(id);
    }


    @PostMapping
    public Product create(@RequestBody Product product) {
        return produitService.createProduct(product);
    }
}
