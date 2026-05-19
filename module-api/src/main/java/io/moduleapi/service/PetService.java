package io.moduleapi.service;

import io.moduleapi.dto.PetRegisterRequest;
import io.moduleapi.dto.PetResponse;
import io.modulecore.repository.MemberRepository;
import io.modulecore.repository.PetRepository;
import io.modulecore.domain.Member;
import io.modulecore.domain.Pet;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PetService {

    private final PetRepository petRepository;
    private final MemberRepository memberRepository;

    @Transactional
    public Long registerPet(String email, PetRegisterRequest request) {
        Member owner = memberRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        Pet pet = new Pet(
                owner,
                request.name(),
                request.breed(),
                request.birthYear(),
                request.weight(),
                request.specialNotes()
        );

        return petRepository.save(pet).getId();
    }

    public List<PetResponse> getMyPets(String email) {
        Member owner = memberRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        return petRepository.findAllByOwner(owner).stream()
                .map(PetResponse::from)
                .collect(Collectors.toList());
    }
}

