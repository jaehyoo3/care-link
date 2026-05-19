package io.modulecore.domain;

import io.modulecore.domain.Member;
import io.modulecore.domain.Pet;
import io.modulecore.global.model.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class CareReservation extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pet_owner_id")
    private Member petOwner;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "expert_id")
    private Member expert;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pet_id")
    private Pet pet;

    @Enumerated(EnumType.STRING)
    private ReservationStatus status;

    private LocalDateTime serviceStartTime;
    private LocalDateTime serviceEndTime;
    private Integer totalAmount;

    public CareReservation(Member petOwner, Member expert, Pet pet, ReservationStatus status, LocalDateTime serviceStartTime, LocalDateTime serviceEndTime, Integer totalAmount) {
        this.petOwner = petOwner;
        this.expert = expert;
        this.pet = pet;
        this.status = status;
        this.serviceStartTime = serviceStartTime;
        this.serviceEndTime = serviceEndTime;
        this.totalAmount = totalAmount;
    }
}

