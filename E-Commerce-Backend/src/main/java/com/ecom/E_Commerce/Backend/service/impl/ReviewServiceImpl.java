package com.ecom.E_Commerce.Backend.service.impl;

import com.ecom.E_Commerce.Backend.dto.ReviewRequest;
import com.ecom.E_Commerce.Backend.dto.ReviewResponse;
import com.ecom.E_Commerce.Backend.entity.Product;
import com.ecom.E_Commerce.Backend.entity.Review;
import com.ecom.E_Commerce.Backend.entity.User;
import com.ecom.E_Commerce.Backend.repository.ProductRepository;
import com.ecom.E_Commerce.Backend.repository.ReviewRepository;
import com.ecom.E_Commerce.Backend.repository.UserRepository;
import com.ecom.E_Commerce.Backend.service.ReviewService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    public ReviewServiceImpl(ReviewRepository reviewRepository, UserRepository userRepository,
                             ProductRepository productRepository) {
        this.reviewRepository = reviewRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
    }

    @Override
    public String addReview(ReviewRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // Prevent duplicate review
        if (reviewRepository.findByUserAndProduct(user, product).isPresent()) {
            return "User already reviewed this product";
        }

        Review review = new Review();
        review.setUser(user);
        review.setProduct(product);
        review.setRating(request.getRating());
        review.setComment(request.getComment());

        reviewRepository.save(review);
        return "Review submitted successfully!";
    }

    @Override
    public List<ReviewResponse> getProductReviews(Long productId) {

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        return reviewRepository.findByProduct(product)
                .stream()
                .map(r -> {
                    ReviewResponse res = new ReviewResponse();
                    res.setUsername(r.getUser().getName());
                    res.setRating(r.getRating());
                    res.setComment(r.getComment());
                    return res;
                }).toList();
    }

    @Override
    public Double getAverageRating(Long productId) {
        return reviewRepository.getAverageRating(productId);
    }

    @Override
    public ReviewResponse addReview(Long userId, ReviewRequest request) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        Review review = new Review();
        review.setProduct(product);
        review.setUser(user);
        review.setRating(request.getRating());
        review.setComment(request.getComment());

        reviewRepository.save(review);

        ReviewResponse response = new ReviewResponse();
        response.setId(review.getId());
        response.setRating(review.getRating());
        response.setComment(review.getComment());
        response.setUsername(user.getName());

        return response;
    }
}
