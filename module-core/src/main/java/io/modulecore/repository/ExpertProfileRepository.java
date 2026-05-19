package io.modulecore.repository;

import io.modulecore.domain.ExpertProfile;
import io.modulecore.domain.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ExpertProfileRepository extends JpaRepository<ExpertProfile, Long> {
    Optional<ExpertProfile> findByMember(Member member);
}

