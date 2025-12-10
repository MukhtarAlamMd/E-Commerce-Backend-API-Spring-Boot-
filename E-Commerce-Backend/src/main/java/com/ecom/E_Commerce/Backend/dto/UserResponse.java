package com.ecom.E_Commerce.Backend.dto;

import lombok.Data;

@Data
public class UserResponse {

    private Long id;
    private String name;
    private String email;
    private String role;
    private boolean active;
}
