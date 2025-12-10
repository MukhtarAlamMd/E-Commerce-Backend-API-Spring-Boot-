package com.ecom.E_Commerce.Backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @Column(nullable = false, unique = true)
  private String username;
  @Column(nullable = false)
  private String password;
  private String name;
  private String fullName;
  private String email;
  private String role; // e.g. ROLE_USER or ROLE_ADMI
    private Boolean active = true; // Admin block/unblock
}
