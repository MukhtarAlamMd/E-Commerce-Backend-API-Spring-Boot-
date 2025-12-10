package com.ecom.E_Commerce.Backend.service.impl;

import com.ecom.E_Commerce.Backend.dto.ProductResponse;
import com.ecom.E_Commerce.Backend.dto.UpdateProductRequest;
import com.ecom.E_Commerce.Backend.entity.Product;
import com.ecom.E_Commerce.Backend.repository.ProductRepository;
import com.ecom.E_Commerce.Backend.service.AdminProductService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class AdminProductServiceImpl implements AdminProductService {

    private final ProductRepository productRepo;

    public AdminProductServiceImpl(ProductRepository productRepo) {
        this.productRepo = productRepo;
    }

    @Override
    public List<ProductResponse> getAllProducts() {
        return productRepo.findAll().stream().map(this::mapToResponse).toList();
    }

    @Override
    public ProductResponse updateProduct(UpdateProductRequest request) {
        Product product = productRepo.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setProductName(request.getName());
        product.setPrice(request.getPrice());
        product.setStock(request.getStock());
        product.setDescription(request.getDescription());
        product.setActive(request.getActive());

        productRepo.save(product);

        return mapToResponse(product);
    }

    @Override
    public ProductResponse toggleActive(Long productId) {
        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setActive(!product.getActive());
        productRepo.save(product);

        return mapToResponse(product);
    }

    @Override
    public void deleteProduct(Long productId) {
        productRepo.deleteById(productId);
    }

    private ProductResponse mapToResponse(Product product) {
        ProductResponse res = new ProductResponse();
        res.setId(product.getId());
        res.setName(product.getProductName());
        res.setPrice(product.getPrice());
        res.setStock(product.getStock());
        res.setActive(product.getActive());
        return res;
    }
}
