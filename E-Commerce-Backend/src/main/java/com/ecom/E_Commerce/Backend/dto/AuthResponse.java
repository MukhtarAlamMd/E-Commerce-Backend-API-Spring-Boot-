package com.ecom.E_Commerce.Backend.dto;
import lombok.*;

@Data @AllArgsConstructor @NoArgsConstructor
public class AuthResponse {
  private String accessToken;
  private String refreshToken;
  private String tokenType; // "Bearer"
}
