package io.modulecore.repository;

import io.modulecore.domain.Member;
import io.modulecore.domain.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findAllByExpert(Member expert);
}

