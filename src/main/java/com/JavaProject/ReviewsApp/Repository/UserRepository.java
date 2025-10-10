package com.JavaProject.ReviewsApp.Repository;

import com.JavaProject.ReviewsApp.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long>{
    Optional<User> findByEmail(String email);
}
