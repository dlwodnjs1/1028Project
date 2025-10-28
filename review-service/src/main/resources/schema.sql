-- 리뷰 테이블 생성
CREATE TABLE IF NOT EXISTS REVIEW (
                                      id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                      movie_title VARCHAR(255) NOT NULL,
    user_name VARCHAR(100) NOT NULL,
    rating INT NOT NULL,
    comment TEXT
    );
