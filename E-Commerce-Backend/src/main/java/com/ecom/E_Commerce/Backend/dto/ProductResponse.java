package com.ecom.E_Commerce.Backend.dto;

import lombok.Data;

@Data
public class ProductResponse {

    private Long id;
    private String name;
    private Double price;
    private Integer stock;
    private Boolean active;
}
