package io.moduleapi.dto;

import io.modulecore.domain.Settlement;
import io.modulecore.domain.SettlementStatus;
import java.time.LocalDate;

public record SettlementResponse(
    Long id,
    LocalDate periodStartDate,
    LocalDate periodEndDate,
    Integer totalServiceAmount,
    Integer platformFee,
    Integer actualPaymentAmount,
    SettlementStatus status
) {
    public static SettlementResponse from(Settlement settlement) {
        return new SettlementResponse(
                settlement.getId(),
                settlement.getPeriodStartDate(),
                settlement.getPeriodEndDate(),
                settlement.getTotalServiceAmount(),
                settlement.getPlatformFee(),
                settlement.getActualPaymentAmount(),
                settlement.getStatus()
        );
    }
}

