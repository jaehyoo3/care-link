package io.modulecore.domain;

import io.modulecore.global.model.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Pet extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id")
    private Member owner;

    private String name;
    private String breed;
    private Integer birthYear;
    private Double weight;
    private String specialNotes;

    public Pet(Member owner, String name, String breed, Integer birthYear, Double weight, String specialNotes) {
        this.owner = owner;
        this.name = name;
        this.breed = breed;
        this.birthYear = birthYear;
        this.weight = weight;
        this.specialNotes = specialNotes;
    }
}

