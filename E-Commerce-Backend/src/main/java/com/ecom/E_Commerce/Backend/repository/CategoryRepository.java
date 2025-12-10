package com.ecom.E_Commerce.Backend.repository;

import com.ecom.E_Commerce.Backend.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    boolean existsByName(String name);
}
