package com.example.e_commerce.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "reviews")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Review {

    @Id
    private String id;

    private String productId;
    private String userId;
    private String userName;
    private int rating;
    private String comment;

    private LocalDateTime createdAt = LocalDateTime.now();
}
