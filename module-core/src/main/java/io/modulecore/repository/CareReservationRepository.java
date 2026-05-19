package io.modulecore.repository;

import io.modulecore.domain.Member;
import io.modulecore.domain.CareReservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CareReservationRepository extends JpaRepository<CareReservation, Long> {
    List<CareReservation> findAllByPetOwner(Member petOwner);
    List<CareReservation> findAllByExpert(Member expert);
}

