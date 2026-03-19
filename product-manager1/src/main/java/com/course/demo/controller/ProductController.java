package com.course.demo.controller;

import com.course.demo.model.Product;
import com.course.demo.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductRepository repo;

    // ✅ 1. Category
    @GetMapping("/category/{category}")
    public List<Product> getByCategory(@PathVariable String category) {
        return repo.findByCategory(category);
    }

    // ✅ 2. Price filter
    @GetMapping("/filter")
    public List<Product> filter(@RequestParam double min, @RequestParam double max) {
        return repo.findByPriceBetween(min, max);
    }

    // ✅ 3. Sorted
    @GetMapping("/sorted")
    public List<Product> sorted() {
        return repo.getProductsSortedByPrice();
    }

    // ✅ 4. Expensive
    @GetMapping("/expensive/{price}")
    public List<Product> expensive(@PathVariable double price) {
        return repo.getExpensiveProducts(price);
    }
    
    // ✅ (Extra for inserting data)
    @PostMapping("/add")
    public Product add(@RequestBody Product p) {
        return repo.save(p);
    }
}