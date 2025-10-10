package com.JavaProject.ReviewsApp.Controller;

import com.JavaProject.ReviewsApp.Model.Review;
import com.JavaProject.ReviewsApp.Service.ReviewService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {
    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @PostMapping
    public Review createReview(@RequestBody Review review) {
        return reviewService.createReview(review);
    }

    @GetMapping("/company/{name}")
    public List<Review> getPublicReviews(@PathVariable String name) {
        return reviewService.getPublicReviewsForCompany(name);
    }
}
