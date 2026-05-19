package io.modulecore.domain;

import io.modulecore.domain.Member;
import io.modulecore.global.model.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Review extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reservation_id")
    private CareReservation reservation;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "writer_id")
    private Member writer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "expert_id")
    private Member expert;

    private Integer score;

    @Column(columnDefinition = "TEXT")
    private String comment;

    public Review(CareReservation reservation, Member writer, Member expert, Integer score, String comment) {
        this.reservation = reservation;
        this.writer = writer;
        this.expert = expert;
        this.score = score;
        this.comment = comment;
    }
}

