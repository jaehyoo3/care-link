package io.modulecore.repository;

import io.modulecore.domain.Member;
import io.modulecore.domain.Settlement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SettlementRepository extends JpaRepository<Settlement, Long> {
    List<Settlement> findAllByExpert(Member expert);
}

