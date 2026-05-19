package io.moduleapi.service;

import io.moduleapi.dto.ExpertProfileRegisterRequest;
import io.modulecore.repository.ExpertProfileRepository;
import io.modulecore.repository.MemberRepository;
import io.modulecore.domain.ExpertProfile;
import io.modulecore.domain.Member;
import io.modulecore.domain.MemberRole;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ExpertProfileService {

    private final ExpertProfileRepository expertProfileRepository;
    private final MemberRepository memberRepository;

    @Transactional
    public Long registerProfile(String email, ExpertProfileRegisterRequest request) {
        Member member = memberRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        if (member.getRole() != MemberRole.EXPERT) {
            throw new IllegalStateException("Only experts can register a profile");
        }

        ExpertProfile profile = new ExpertProfile(
                member,
                request.expertType(),
                request.baseLatitude(),
                request.baseLongitude(),
                request.hourlyRate(),
                request.introduction()
        );

        return expertProfileRepository.save(profile).getId();
    }
}

