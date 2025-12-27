package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import com.examly.springapp.service.ProductService;
import com.examly.springapp.model.Product;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService service;

    @PostMapping
    public ResponseEntity<?> add(@RequestBody Product product) {
        return new ResponseEntity<>(service.save(product), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<?> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Product product) {
        return ResponseEntity.ok(service.update(id, product));
    }

    @GetMapping("/category/{name}")
    public ResponseEntity<?> byCategory(@PathVariable String name) {
        return ResponseEntity.ok(service.findByCategoryName(name));
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<?> byName(@PathVariable String name) {
        List<Product> list = service.findByName(name);
        if (list.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No products found with name: " + name);
        }
        return ResponseEntity.ok(list);
    }
}
