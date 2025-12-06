package com.example.e_commerce.service;

import com.example.e_commerce.model.Product;
import com.example.e_commerce.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public List<Product> getAll() {
        return productRepository.findAll();
    }

    public Product getById(String id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public Page<Product> getByCategory(String categoryId, int page, int size, String sortBy, String direction) {
        Sort sort = direction.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return productRepository.findByCategoryId(categoryId, pageable);
    }

    public Page<Product> search(String keyword, int page, int size, String sortBy, String direction) {
        Sort sort = direction.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return productRepository.findByNameContainingIgnoreCase(keyword, pageable);
    }

    public Page<Product> getFeatured(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        return productRepository.findByIsFeaturedTrue(pageable);
    }

    public Page<Product> getNewArrivals(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        LocalDateTime lastMonth = LocalDateTime.now().minusMonths(1);
        return productRepository.findByCreatedAtAfter(lastMonth, pageable);
    }

    public Page<Product> filterByPrice(double min, double max, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return productRepository.findByPriceBetween(min, max, pageable);
    }

    public Page<Product> filterByRating(double minRating, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return productRepository.findByRatingGreaterThanEqual(minRating, pageable);
    }

    public Product create(Product p) {
        p.setId(null);
        if (p.getCreatedAt() == null) p.setCreatedAt(LocalDateTime.now());
        return productRepository.save(p);
    }

    public Product update(String id, Product updated) {
        Product existing = getById(id);

        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());
        existing.setPrice(updated.getPrice());
        existing.setStock(updated.getStock());
        existing.setImages(updated.getImages());
        existing.setCategoryId(updated.getCategoryId());
        existing.setRating(updated.getRating());
        existing.setRatingsCount(updated.getRatingsCount());
        existing.setSpecs(updated.getSpecs());
        existing.setFeatured(updated.isFeatured());
        existing.setCreatedAt(updated.getCreatedAt());

        return productRepository.save(existing);
    }

    public void delete(String id) {
        productRepository.deleteById(id);
    }
    public List<Product> simpleSearch(String keyword) {
        return productRepository.findByNameContainingIgnoreCase(keyword);
    }

}
