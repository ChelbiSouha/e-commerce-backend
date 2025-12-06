package com.example.e_commerce.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Document(collection = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {

    @Id
    private String id;

    private String name;
    private String description;
    private double price;
    private int stock;

    private List<String> images;
    private String categoryId;
    private double rating;
    private int ratingsCount;
    private Map<String, String> specs;

    private boolean isFeatured = false;
    private LocalDateTime createdAt = LocalDateTime.now();
}
