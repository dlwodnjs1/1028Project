package com.example.review.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "REVIEW")
@Data
public class Review {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String movieTitle; // 🎬 영화 이름 직접 입력
    private String userName;   // 👤 유저 이름 직접 입력
    private Integer rating;    // 평점
    private String comment;    // 리뷰 내용
}
