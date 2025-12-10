package com.ecom.E_Commerce.Backend.service;

import com.ecom.E_Commerce.Backend.dto.ProductResponse;
import com.ecom.E_Commerce.Backend.dto.UpdateProductRequest;

import java.util.List;

public interface AdminProductService {

    List<ProductResponse> getAllProducts();

    ProductResponse updateProduct(UpdateProductRequest request);

    ProductResponse toggleActive(Long productId);

    void deleteProduct(Long productId);
}
