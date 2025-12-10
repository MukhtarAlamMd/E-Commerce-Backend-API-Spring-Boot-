package com.ecom.E_Commerce.Backend.dto;

import java.time.LocalDateTime;

public class ApiErrorResponse {

    public ApiErrorResponse(String message, String path, int statusCode) {
        LocalDateTime timestamp = LocalDateTime.now();
    }

    // getters and setters
}
