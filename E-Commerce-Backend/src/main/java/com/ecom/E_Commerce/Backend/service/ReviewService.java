package com.ecom.E_Commerce.Backend.service;

import com.ecom.E_Commerce.Backend.dto.ReviewRequest;
import com.ecom.E_Commerce.Backend.dto.ReviewResponse;

import java.util.List;

public interface ReviewService {
    String addReview(ReviewRequest request);
    List<ReviewResponse> getProductReviews(Long productId);
    Double getAverageRating(Long productId);
    ReviewResponse addReview(Long userId, ReviewRequest request);
}
