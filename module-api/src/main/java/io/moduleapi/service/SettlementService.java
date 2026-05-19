package io.moduleapi.service;

import io.moduleapi.dto.SettlementResponse;
import io.modulecore.repository.MemberRepository;
import io.modulecore.domain.Member;
import io.modulecore.repository.SettlementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SettlementService {

    private final SettlementRepository settlementRepository;
    private final MemberRepository memberRepository;

    public List<SettlementResponse> getMySettlements(String email) {
        Member expert = memberRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        return settlementRepository.findAllByExpert(expert).stream()
                .map(SettlementResponse::from)
                .collect(Collectors.toList());
    }
}

