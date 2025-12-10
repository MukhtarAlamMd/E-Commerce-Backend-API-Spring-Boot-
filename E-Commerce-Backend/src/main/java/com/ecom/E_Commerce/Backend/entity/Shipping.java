package com.ecom.E_Commerce.Backend.entity;

import com.ecom.E_Commerce.Backend.enums.ShippingStatus;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class Shipping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String trackingNumber;
    private String courierName;
    private LocalDateTime shippedDate;
    private LocalDateTime deliveredDate;

    @Enumerated(EnumType.STRING)
    private ShippingStatus status = ShippingStatus.PENDING;

    @OneToOne
    private Order order;
}
