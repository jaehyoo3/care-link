package io.moduleapi.service;

import io.moduleapi.dto.MemberLoginRequest;
import io.moduleapi.dto.MemberLoginResponse;
import io.moduleapi.dto.MemberSignupRequest;
import io.moduleapi.global.security.jwt.JwtProvider;
import io.modulecore.repository.MemberRepository;
import io.modulecore.domain.Member;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MemberService {

    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;

    @Transactional
    public Long signup(MemberSignupRequest request) {
        if (memberRepository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("Email already exists");
        }

        Member member = new Member(
                request.email(),
                passwordEncoder.encode(request.password()),
                request.name(),
                request.phoneNumber(),
                request.role()
        );

        return memberRepository.save(member).getId();
    }

    public MemberLoginResponse login(MemberLoginRequest request) {
        Member member = memberRepository.findByEmail(request.email())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        if (!passwordEncoder.matches(request.password(), member.getPassword())) {
            throw new IllegalArgumentException("Invalid password");
        }

        String token = jwtProvider.createToken(member.getEmail(), member.getRole().name());
        return new MemberLoginResponse(token, member.getEmail());
    }
}

