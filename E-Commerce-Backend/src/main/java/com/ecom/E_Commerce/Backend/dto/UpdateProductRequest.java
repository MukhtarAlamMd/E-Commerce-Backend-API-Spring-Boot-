package com.ecom.E_Commerce.Backend.dto;

import lombok.Data;

@Data
public class UpdateProductRequest {

    private Long productId;
    private String name;
    private Double price;
    private Integer stock;
    private String description;
    private Boolean active;
}
