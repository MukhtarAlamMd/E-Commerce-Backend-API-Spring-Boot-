package com.ecom.E_Commerce.Backend.controller;
import com.ecom.E_Commerce.Backend.entity.Product;
import com.ecom.E_Commerce.Backend.repository.ProductRepository;
import com.ecom.E_Commerce.Backend.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    @Autowired
    private ProductService productService;

        @Autowired
        private ProductRepository productRepo;

        @PreAuthorize("hasAnyRole('ADMIN')")
        @PostMapping("/upload")
        public ResponseEntity<?> addProduct(@Valid
                @RequestParam("name") String name,
                @RequestParam("price") double price,
                @RequestParam("description") String description,
                @RequestParam("image") MultipartFile image) {

            try {
                String fileName= System.currentTimeMillis()+"_"+image.getOriginalFilename();
                Path imagePath= Paths.get("uploads/" + fileName);
                Files.createDirectories(imagePath.getParent());
                Files.write(imagePath,image.getBytes());

                Product p = new Product();
                p.setProductName(name);
                p.setPrice(price);
                p.setDescription(description);
                p.setImageUrl(fileName);

                productRepo.save(p);

                return ResponseEntity.ok(p);
            } catch (Exception e) {
                return ResponseEntity.badRequest().body("Error uploading Book: "+e.getMessage());
            }
        }

    @PreAuthorize("hasAnyRole('ADMIN')")
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product product) {
        return productService.updateProduct(id, product);
    }

    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @PreAuthorize("hasAnyRole('ADMIN')")
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) {
        return productService.deleteProduct(id);
    }

    @GetMapping("/by-category/{categoryId}")
    public ResponseEntity<List<Product>> getProductsByCategory(@PathVariable Long categoryId) {

        List<Product> products = productRepo.findByCategoryId(categoryId);

        return ResponseEntity.ok(products);
    }
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @GetMapping("/search")
    public ResponseEntity<List<Product>> searchProducts(@RequestParam("name") String name) {

        List<Product> products = productRepo.findByProductNameContainingIgnoreCase(name);

        return ResponseEntity.ok(products);
    }
}
