package com.ecom.E_Commerce.Backend.service.impl;

import com.ecom.E_Commerce.Backend.dto.CategoryRequest;
import com.ecom.E_Commerce.Backend.entity.Category;
import com.ecom.E_Commerce.Backend.repository.CategoryRepository;
import com.ecom.E_Commerce.Backend.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    CategoryRepository categoryRepo;

    @Override
    public String addCategory(CategoryRequest req) {
        Category category = new Category();
        category.setName(req.getName());
        categoryRepo.save(category);
        return "Category Added Successfully";
    }

    @Override
    public String updateCategory(Long id, CategoryRequest request) {
        return "";
    }

    @Override
    public String deleteCategory(Long id) {
        return "";
    }

    @Override
    public List<Category> getAllCategories() {
        return null;
    }
}
