package com.ecom.E_Commerce.Backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private String message;
    private String email;
    private boolean readFlag = false;

    private LocalDateTime createdAt = LocalDateTime.now();
}
