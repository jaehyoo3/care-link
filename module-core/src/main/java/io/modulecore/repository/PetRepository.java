package io.modulecore.repository;

import io.modulecore.domain.Member;
import io.modulecore.domain.Pet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PetRepository extends JpaRepository<Pet, Long> {
    List<Pet> findAllByOwner(Member owner);
}

