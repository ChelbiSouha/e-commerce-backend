package com.example.e_commerce.service;

import com.example.e_commerce.model.Category;
import com.example.e_commerce.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public List<Category> getAll() {
        return categoryRepository.findAll();
    }

    public Category getById(String id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
    }

    public Category create(Category c) {
        c.setId(null);
        return categoryRepository.save(c);
    }

    public Category update(String id, Category updated) {
        Category existing = getById(id);

        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());

        return categoryRepository.save(existing);
    }

    public void delete(String id) {
        categoryRepository.deleteById(id);
    }
}
