package com.JavaProject.ReviewsApp.Model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;  // or anonymous ID later
    private String email;

    private boolean verified; // true if verified employee

    @Column(length = 100)
    private String company;   // optional, for verified users
}
