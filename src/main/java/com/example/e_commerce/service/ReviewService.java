package com.example.e_commerce.service;

import com.example.e_commerce.model.Product;
import com.example.e_commerce.model.Review;
import com.example.e_commerce.repository.ProductRepository;
import com.example.e_commerce.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final ProductRepository productRepository;

    public Review addReview(Review review) {
        review.setId(null);
        Review saved = reviewRepository.save(review);
        updateProductRating(review.getProductId());
        return saved;
    }

    public List<Review> getReviewsByProduct(String productId) {
        return reviewRepository.findByProductId(productId);
    }

    public void deleteReview(String reviewId) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new RuntimeException("Review not found"));
        reviewRepository.deleteById(reviewId);
        updateProductRating(review.getProductId());
    }

    public Review updateReview(String reviewId, Review updated) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new RuntimeException("Review not found"));

        review.setRating(updated.getRating());
        review.setComment(updated.getComment());

        Review saved = reviewRepository.save(review);
        updateProductRating(review.getProductId());
        return saved;
    }

    private void updateProductRating(String productId) {
        List<Review> reviews = reviewRepository.findByProductId(productId);
        double avgRating = reviews.stream().mapToInt(Review::getRating).average().orElse(0.0);
        int count = reviews.size();

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setRating(avgRating);
        product.setRatingsCount(count);
        productRepository.save(product);
    }
}
