package io.modulecore.repository;

import io.modulecore.domain.ChatRoom;
import io.modulecore.domain.CareReservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ChatRoomRepository extends JpaRepository<ChatRoom, Long> {
    Optional<ChatRoom> findByReservation(CareReservation reservation);
}

