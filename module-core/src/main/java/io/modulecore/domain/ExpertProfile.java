package io.modulecore.domain;

import io.modulecore.global.model.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ExpertProfile extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id")
    private Member member;

    @Enumerated(EnumType.STRING)
    private ExpertType expertType;

    private Double baseLatitude;
    private Double baseLongitude;

    private Integer hourlyRate;

    @Column(columnDefinition = "TEXT")
    private String introduction;

    private Double averageRating = 0.0;
    private Integer reviewCount = 0;

    public ExpertProfile(Member member, ExpertType expertType, Double baseLatitude, Double baseLongitude, Integer hourlyRate, String introduction) {
        this.member = member;
        this.expertType = expertType;
        this.baseLatitude = baseLatitude;
        this.baseLongitude = baseLongitude;
        this.hourlyRate = hourlyRate;
        this.introduction = introduction;
    }
}

