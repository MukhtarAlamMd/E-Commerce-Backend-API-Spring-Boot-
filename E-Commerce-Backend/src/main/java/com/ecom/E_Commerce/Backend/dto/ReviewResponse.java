package com.ecom.E_Commerce.Backend.dto;

import lombok.Data;

@Data
public class ReviewResponse {
    private Long id;
    private String username;
    private Integer rating;
    private String comment;
}
