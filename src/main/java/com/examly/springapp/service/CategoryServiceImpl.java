package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.repository.CategoryRepo;
import com.examly.springapp.model.Category;
import java.util.List;
import org.springframework.data.domain.*;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepo repo;

    public Category save(Category category) {
        return repo.save(category);
    }

    public List<Category> findAll() {
        return repo.findAll();
    }

    public Category findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Category update(Long id, Category category) {
        Category old = repo.findById(id).orElse(null);
        old.setCategoryName(category.getCategoryName());
        return repo.save(old);
    }

    public Page<Category> findPaged(int page, int size) {
        return repo.findAll(PageRequest.of(page, size));
    }
}
