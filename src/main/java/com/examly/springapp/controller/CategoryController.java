package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import com.examly.springapp.service.CategoryService;
import com.examly.springapp.model.Category;
import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    @Autowired
    private CategoryService service;

    @PostMapping
    public ResponseEntity<?> add(@RequestBody(required = false) Category category) {
        if (category == null) return ResponseEntity.badRequest().build();
        return new ResponseEntity<>(service.save(category), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<?> getAll() {
        List<Category> list = service.findAll();
        if (list.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Category category) {
        return ResponseEntity.ok(service.update(id, category));
    }

    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<?> pagination(@PathVariable int page, @PathVariable int size) {
        return ResponseEntity.ok(service.findPaged(page, size));
    }
    @DeleteMapping("/{id}")
      public void delete(@PathVariable Long id) {
}

}
