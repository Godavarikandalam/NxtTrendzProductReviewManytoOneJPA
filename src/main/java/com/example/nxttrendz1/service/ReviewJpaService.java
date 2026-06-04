package com.example.nxttrendz1.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;
import com.example.nxttrendz1.repository.ReviewJpaRepository;
import com.example.nxttrendz1.repository.ReviewRepository;
import com.example.nxttrendz1.repository.ProductJpaRepository;
import com.example.nxttrendz1.model.Product;
import com.example.nxttrendz1.model.Review;

@Service
public class ReviewJpaService implements ReviewRepository{

    @Autowired
    private ReviewJpaRepository reviewJpaRepository;

    @Autowired
    private ProductJpaRepository productJpaRepository;

    @Override
    public ArrayList<Review> getReviews(){
        List<Review> reviewList = reviewJpaRepository.findAll();
        ArrayList<Review> reviews = new ArrayList<>(reviewList);
        return reviews;
    }

    @Override
    public Review getReviewById(int reviewId){
        try{
            Review review = reviewJpaRepository.findById(reviewId).get();
            return review;
        }
        catch(Exception e){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

    @Override
    public Product getProductById(int reviewId){
        try{
            Review review = reviewJpaRepository.findById(reviewId).get();
            return review.getProduct();
        }
        catch(Exception e){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

    @Override
    public Review addReview(Review review){
        Product product  = review.getProduct();
        int productId  = product.getProductId();
        try{
            Product newProduct= productJpaRepository.findById(productId).get();
            review.setProduct(newProduct);
            reviewJpaRepository.save(review);
            return review;
        }
        catch(Exception e){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Wrong ProductId");
        }
    }

    @Override
    public Review updateReview(int reviewId,Review review){
        try{
            Review existingReview = reviewJpaRepository.findById(reviewId).get();
            if (review.getReviewContent()!=null){
                existingReview.setReviewContent(review.getReviewContent());
            }
            if (review.getRating()!=0){
                existingReview.setRating(review.getRating());
            }
            if (review.getProduct()!=null){
                Product product = review.getProduct();
                int productId  = product.getProductId();
                Product newProduct= productJpaRepository.findById(productId).get();
                existingReview.setProduct(newProduct);
            }
            reviewJpaRepository.save(existingReview);
            return existingReview;
        }
        catch(Exception e){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

    @Override
    public void deleteReview(int reviewId){
        try{
            reviewJpaRepository.deleteById(reviewId);
        }
        catch(Exception e){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        throw new ResponseStatusException(HttpStatus.NO_CONTENT);
    }
    
}