package com.ecom.E_Commerce.Backend.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer rating;  // 1 to 5

    private String comment;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;     // Who reviewed

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;   // Reviewed Product

    private LocalDateTime createdAt = LocalDateTime.now();
}
