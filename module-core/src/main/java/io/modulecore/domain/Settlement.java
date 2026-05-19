package io.modulecore.domain;

import io.modulecore.domain.Member;
import io.modulecore.global.model.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Settlement extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "expert_id")
    private Member expert;

    private LocalDate periodStartDate;
    private LocalDate periodEndDate;

    private Integer totalServiceAmount;
    private Integer platformFee;
    private Integer actualPaymentAmount;

    @Enumerated(EnumType.STRING)
    private SettlementStatus status;

    public Settlement(Member expert, LocalDate periodStartDate, LocalDate periodEndDate, Integer totalServiceAmount, Integer platformFee, Integer actualPaymentAmount, SettlementStatus status) {
        this.expert = expert;
        this.periodStartDate = periodStartDate;
        this.periodEndDate = periodEndDate;
        this.totalServiceAmount = totalServiceAmount;
        this.platformFee = platformFee;
        this.actualPaymentAmount = actualPaymentAmount;
        this.status = status;
    }
}

