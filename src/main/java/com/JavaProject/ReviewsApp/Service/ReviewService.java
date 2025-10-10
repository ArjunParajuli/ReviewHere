package com.JavaProject.ReviewsApp.Service;

import com.JavaProject.ReviewsApp.Model.Company;
import com.JavaProject.ReviewsApp.Model.Review;
import com.JavaProject.ReviewsApp.Repository.CompanyRepository;
import com.JavaProject.ReviewsApp.Repository.ReviewRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewService {
    private final ReviewRepository reviewRepo;
    private final CompanyRepository companyRepo;

    public ReviewService(ReviewRepository reviewRepo, CompanyRepository companyRepo) {
        this.reviewRepo = reviewRepo;
        this.companyRepo = companyRepo;
    }

    public Review createReview(Review review) {
        return reviewRepo.save(review);
    }

    public List<Review> getPublicReviewsForCompany(String companyName) {
        Company company = companyRepo.findByName(companyName).orElse(null);
        if (company == null) return List.of();
        return reviewRepo.findByCompanyAndIsPublicTrue(company);
    }
}
