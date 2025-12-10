package com.ecom.E_Commerce.Backend.service;

import com.ecom.E_Commerce.Backend.dto.CategoryRequest;
import com.ecom.E_Commerce.Backend.entity.Category;

import java.util.List;

public interface AdminService {

    String updateCategory(Long id, CategoryRequest request);
    String deleteCategory(Long id);
    List<Category> getAllCategories();

    String addCategory(CategoryRequest req);
}
