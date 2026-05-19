package io.modulecore.domain;

import io.modulecore.domain.CareReservation;
import io.modulecore.global.model.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ChatRoom extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reservation_id")
    private CareReservation reservation;

    @Enumerated(EnumType.STRING)
    private ChatRoomStatus status;

    public ChatRoom(CareReservation reservation, ChatRoomStatus status) {
        this.reservation = reservation;
        this.status = status;
    }
}

