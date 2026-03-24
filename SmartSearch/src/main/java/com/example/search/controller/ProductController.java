package com.example.search.controller;

import com.example.search.model.Product;
import com.example.search.service.SearchService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/products")
public class ProductController {

    private final SearchService service;

    public ProductController(SearchService service) {
        this.service = service;
    }

    @GetMapping("/default")
    public List<Product> defaultProducts() {
        return service.defaultProducts();
    }

    @GetMapping("/search")
    public List<Product> search(@RequestParam String q) {
        return service.search(q);
    }
}