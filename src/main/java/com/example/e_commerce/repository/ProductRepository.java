package com.example.e_commerce.repository;

import com.example.e_commerce.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface ProductRepository extends MongoRepository<Product, String> {

    List<Product> findByCategoryId(String categoryId);

    List<Product> findByNameContainingIgnoreCase(String keyword);

    Page<Product> findByCategoryId(String categoryId, Pageable pageable);

    Page<Product> findByNameContainingIgnoreCase(String keyword, Pageable pageable);

    Page<Product> findByIsFeaturedTrue(Pageable pageable);

    Page<Product> findByCreatedAtAfter(LocalDateTime date, Pageable pageable);

    Page<Product> findByPriceBetween(double min, double max, Pageable pageable);

    Page<Product> findByRatingGreaterThanEqual(double minRating, Pageable pageable);
}
