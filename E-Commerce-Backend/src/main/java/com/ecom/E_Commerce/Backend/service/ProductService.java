package com.ecom.E_Commerce.Backend.service;

import com.ecom.E_Commerce.Backend.entity.Product;

import java.util.List;

public interface ProductService {
    Product addProduct(Product product);
    Product updateProduct(Long id, Product product);
    List<Product> getAllProducts();
    Product getProductById(Long id);
    String deleteProduct(Long id);
   // List<Product> searchProducts(String name);
   // List<Product> getProductsByCategory(Long categoryId);
}
