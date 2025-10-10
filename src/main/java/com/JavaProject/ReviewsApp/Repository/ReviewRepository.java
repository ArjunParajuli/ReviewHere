package com.JavaProject.ReviewsApp.Repository;

import com.JavaProject.ReviewsApp.Model.Company;
import com.JavaProject.ReviewsApp.Model.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByCompanyAndIsPublicTrue(Company company);
}
