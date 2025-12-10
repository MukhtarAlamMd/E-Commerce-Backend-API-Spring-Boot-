package com.ecom.E_Commerce.Backend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequest {

    @NotBlank(message = "Name is required")
    private String name;

    @Email(message = "Enter valid email")
    private String email;

    @NotBlank(message = "Password required")
    @Size(min = 6, message = "Password must contain 6 characters")
    private String password;
    @NotBlank(message = "Role cannot be empty")
    @Pattern(regexp = "ADMIN|USER|VENDOR|DELIVERY",
            message = "Role must be ADMIN, USER, VENDOR, or DELIVERY")
    private String role;
}
