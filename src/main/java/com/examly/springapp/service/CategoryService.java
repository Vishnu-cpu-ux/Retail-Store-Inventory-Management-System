package com.examly.springapp.service;

import com.examly.springapp.model.Category;
import org.springframework.data.domain.Page;
import java.util.List;

public interface CategoryService {

    Category save(Category category);

    List<Category> findAll();

    Category findById(Long id);

    Category update(Long id, Category category);

    Page<Category> findPaged(int page, int size);
}
