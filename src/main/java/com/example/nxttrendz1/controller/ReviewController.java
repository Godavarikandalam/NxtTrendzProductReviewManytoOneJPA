package com.example.nxttrendz1.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import com.example.nxttrendz1.service.ReviewJpaService;
import com.example.nxttrendz1.model.Review;
import com.example.nxttrendz1.model.Product;
@RestController
public class ReviewController{

    @Autowired
    public ReviewJpaService reviewService;

    @GetMapping("/products/reviews")
    public ArrayList<Review> getReviews(){
        return reviewService.getReviews();
    }

    @GetMapping("/products/reviews/{reviewId}")
    public Review getReviewById(@PathVariable int reviewId){
        return reviewService.getReviewById(reviewId);
    }
    @GetMapping("/reviews/{reviewId}/product")
    public Product getProductById(@PathVariable int reviewId){
        return reviewService.getProductById(reviewId);
    }
    @PostMapping("/products/reviews")
    public Review addReview(@RequestBody Review review){
        return reviewService.addReview(review);
    }
    @PutMapping("/products/reviews/{reviewId}")
    public Review updateReview(@PathVariable int reviewId,@RequestBody Review review){
        return reviewService.updateReview(reviewId,review);
    }
    @DeleteMapping("/products/reviews/{reviewId}")
    public void deleteReview(@PathVariable int reviewId){
        reviewService.deleteReview(reviewId);
    }
    
}