package com.tribal.crafts.controller;

import com.tribal.crafts.dto.ReviewRequest;
import com.tribal.crafts.entity.Review;
import com.tribal.crafts.service.ReviewService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    @GetMapping("/{productId}")
    public ResponseEntity<List<Review>> getReviews(@PathVariable Long productId) {
        return ResponseEntity.ok(reviewService.getReviewsByProduct(productId));
    }

    @PostMapping
    public ResponseEntity<Review> addReview(@Valid @RequestBody ReviewRequest reviewRequest, Authentication authentication) {
        String username = authentication.getName();
        return ResponseEntity.ok(reviewService.addReview(reviewRequest, username));
    }
}
