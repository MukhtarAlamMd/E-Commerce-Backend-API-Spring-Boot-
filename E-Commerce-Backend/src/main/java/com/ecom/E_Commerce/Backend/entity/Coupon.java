package com.ecom.E_Commerce.Backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
public class Coupon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String code;           // e.g., SAVE10
    private Double discountPercent; // e.g., 10%
    private Double maxDiscount;     // e.g., max discount Rs.150
    private LocalDate expiryDate;
    private Boolean active = true;  // true/false
}
