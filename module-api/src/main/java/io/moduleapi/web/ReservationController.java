package io.moduleapi.web;
import io.moduleapi.dto.ReservationRequest;
import io.moduleapi.dto.ReviewCreateRequest;
import io.moduleapi.service.ReservationService;
import io.modulecore.domain.ReservationStatus;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService reservationService;

    @PostMapping
    public ResponseEntity<Long> createReservation(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody ReservationRequest request) {
        return ResponseEntity.ok(reservationService.createReservation(userDetails.getUsername(), request));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Void> updateStatus(
            @PathVariable Long id,
            @RequestParam ReservationStatus status) {
        reservationService.updateStatus(id, status);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/reviews")
    public ResponseEntity<Long> createReview(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody ReviewCreateRequest request) {
        return ResponseEntity.ok(reservationService.createReview(userDetails.getUsername(), request));
    }
}

