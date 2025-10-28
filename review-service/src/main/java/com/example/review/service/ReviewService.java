package com.example.review.service;

import com.example.review.model.Review;
import com.example.review.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;

    // 리뷰 저장
    public Review saveReview(Review review) {
        return reviewRepository.save(review);
    }

    // 전체 리뷰 목록
    public List<Review> getAllReviews() {
        return reviewRepository.findAll();
    }

    // 영화 제목으로 검색
    public List<Review> getReviewsByMovie(String movieTitle) {
        return reviewRepository.findByMovieTitle(movieTitle);
    }

    // 유저 이름으로 검색
    public List<Review> getReviewsByUser(String userName) {
        return reviewRepository.findByUserName(userName);
    }

    // 단일 리뷰 조회
    public Review getReviewById(Long id) {
        return reviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found"));
    }

    // 리뷰 삭제
    public void deleteReview(Long id) {
        reviewRepository.deleteById(id);
    }
}
