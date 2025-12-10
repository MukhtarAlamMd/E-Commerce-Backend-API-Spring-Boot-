package com.ecom.E_Commerce.Backend.repository;


import com.ecom.E_Commerce.Backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface UserRepository extends JpaRepository<User, Long> {
  Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);   // ← ADD THIS
  boolean existsByUsername(String username);
}
