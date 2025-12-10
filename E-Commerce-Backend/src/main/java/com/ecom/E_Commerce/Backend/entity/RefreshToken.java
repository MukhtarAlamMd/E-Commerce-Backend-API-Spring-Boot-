package com.ecom.E_Commerce.Backend.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity
@Table(name = "refresh_tokens", uniqueConstraints = @UniqueConstraint(columnNames = {"user_id"}))
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class RefreshToken {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
  @Column(nullable = false) private String token;
  @Column(nullable = false) private Instant expiryDate;
  @OneToOne(fetch = FetchType.LAZY) @JoinColumn(name="user_id") private User user;
}
