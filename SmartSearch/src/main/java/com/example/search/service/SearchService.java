package com.example.search.service;

import com.example.search.model.Product;
import com.example.search.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class SearchService {

    private final ProductRepository repo;

    public SearchService(ProductRepository repo) {
        this.repo = repo;
    }

    // products visible on UI load
    public List<Product> defaultProducts() {
        return repo.findAll()
                .stream()
                .filter(p -> p.isDefaultVisible())
                .collect(Collectors.toList());
    }

    // exact + fuzzy search

    public List<Product> search(String query) {

        if (query == null || query.trim().isEmpty()) {
            return defaultProducts();
        }

        String q = query.trim().toLowerCase();
        List<Product> all = repo.findAll();

//         FULL EXACT MATCH
        List<Product> exact = all.stream()
                .filter(p -> p.getName() != null &&
                        p.getName().equalsIgnoreCase(q))
                .toList();

       
        if (!exact.isEmpty()) {
            return exact;
        }

//         WORD-LEVEL MATCH (iphone 15 ≠ iphone 17)
        List<Product> partial = all.stream()
                .filter(p -> p.getName() != null &&
                        p.getName().toLowerCase().startsWith(q))
                .toList();

        if (!partial.isEmpty()) {
            return partial;
        }

//        FUZZY MATCH (typo handling)
        List<Product> fuzzy = new ArrayList<>();

        for (Product p : all) {
            String name = p.getName().toLowerCase();
            if (levenshtein(q, name) <= 2) {
                fuzzy.add(p);
            }
        }

        return fuzzy;
    }

    // Levenshtein distance
    private int levenshtein(String a, String b) {
        int[][] dp = new int[b.length() + 1][a.length() + 1];

        for (int i = 0; i <= b.length(); i++) dp[i][0] = i;
        for (int j = 0; j <= a.length(); j++) dp[0][j] = j;

        for (int i = 1; i <= b.length(); i++) {
            for (int j = 1; j <= a.length(); j++) {
                if (b.charAt(i - 1) == a.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    dp[i][j] = 1 + Math.min(
                            dp[i - 1][j - 1],
                            Math.min(dp[i][j - 1], dp[i - 1][j])
                    );
                }
            }
        }
        return dp[b.length()][a.length()];
    }
}
