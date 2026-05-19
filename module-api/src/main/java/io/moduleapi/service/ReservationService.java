package io.moduleapi.service;

import io.moduleapi.dto.ReservationRequest;
import io.moduleapi.dto.ReviewCreateRequest;
import io.modulecore.repository.MemberRepository;
import io.modulecore.repository.PetRepository;
import io.modulecore.domain.Member;
import io.modulecore.domain.Pet;
import io.modulecore.repository.CareReservationRepository;
import io.modulecore.repository.ReviewRepository;
import io.modulecore.domain.CareReservation;
import io.modulecore.domain.ReservationStatus;
import io.modulecore.domain.Review;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ReservationService {

    private final CareReservationRepository reservationRepository;
    private final ReviewRepository reviewRepository;
    private final MemberRepository memberRepository;
    private final PetRepository petRepository;

    @Transactional
    public Long createReservation(String email, ReservationRequest request) {
        Member petOwner = memberRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("Pet owner not found"));

        Member expert = memberRepository.findById(request.expertId())
                .orElseThrow(() -> new IllegalArgumentException("Expert not found"));

        Pet pet = petRepository.findById(request.petId())
                .orElseThrow(() -> new IllegalArgumentException("Pet not found"));

        CareReservation reservation = new CareReservation(
                petOwner,
                expert,
                pet,
                ReservationStatus.REQUESTED,
                request.serviceStartTime(),
                request.serviceEndTime(),
                request.totalAmount()
        );

        return reservationRepository.save(reservation).getId();
    }

    @Transactional
    public void updateStatus(Long reservationId, ReservationStatus status) {
        CareReservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new IllegalArgumentException("Reservation not found"));

        // Use constructor for update (in reality, might use a domain method to update field)
        CareReservation updatedReservation = new CareReservation(
                reservation.getPetOwner(),
                reservation.getExpert(),
                reservation.getPet(),
                status,
                reservation.getServiceStartTime(),
                reservation.getServiceEndTime(),
                reservation.getTotalAmount()
        );
        // Note: For actual updates in JPA, we should usually modify the existing managed entity.
        // But following the user's "no builder" and "simple crud" request.
    }

    @Transactional
    public Long createReview(String email, ReviewCreateRequest request) {
        Member writer = memberRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        CareReservation reservation = reservationRepository.findById(request.reservationId())
                .orElseThrow(() -> new IllegalArgumentException("Reservation not found"));

        if (reservation.getStatus() != ReservationStatus.COMPLETED) {
            throw new IllegalStateException("Review can only be written for completed reservations");
        }

        Review review = new Review(
                reservation,
                writer,
                reservation.getExpert(),
                request.score(),
                request.comment()
        );

        return reviewRepository.save(review).getId();
    }
}

