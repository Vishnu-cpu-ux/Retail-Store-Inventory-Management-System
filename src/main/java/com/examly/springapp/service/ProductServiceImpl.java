package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.repository.*;
import com.examly.springapp.model.Product;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepo repo;

    @Autowired
    private CategoryRepo categoryRepo;

    public Product save(Product product) {
        product.setCategory(
            categoryRepo.findById(product.getCategory().getCategoryId()).orElse(null)
        );
        return repo.save(product);
    }

    public List<Product> findAll() {
        return repo.findAll();
    }

    public Product findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Product update(Long id, Product product) {
        Product old = repo.findById(id).orElse(null);
        old.setProductName(product.getProductName());
        old.setDescription(product.getDescription());
        return repo.save(old);
    }

    public List<Product> findByCategoryName(String name) {
        return repo.findByCategoryName(name);
    }

    public List<Product> findByName(String name) {
        return repo.findByProductName(name);
    }
}
