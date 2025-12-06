package com.example.e_commerce.controller;

import com.example.e_commerce.model.Category;
import com.example.e_commerce.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
@CrossOrigin("*")
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping
    public List<Category> getAll() {
        return categoryService.getAll();
    }

    @GetMapping("/{id}")
    public Category getById(@PathVariable String id) {
        return categoryService.getById(id);
    }

    @PostMapping
    public Category create(@RequestBody Category c) {
        return categoryService.create(c);
    }

    @PutMapping("/{id}")
    public Category update(@PathVariable String id, @RequestBody Category c) {
        return categoryService.update(id, c);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        categoryService.delete(id);
    }
}
