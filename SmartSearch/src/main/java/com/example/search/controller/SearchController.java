package com.example.search.controller;

import com.example.search.model.Product;
import com.example.search.service.SearchService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class SearchController {

    private final SearchService service;

    public SearchController(SearchService service) {
        this.service = service;
    }

    // default products (page load)
    @GetMapping("/products")
    public List<Product> defaultProducts() {
        return service.defaultProducts();
    }

    // search API
    @GetMapping("/search")
    public List<Product> search(@RequestParam String q) {
        return service.search(q);
    }
}
