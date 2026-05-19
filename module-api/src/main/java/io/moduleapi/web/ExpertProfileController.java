package io.moduleapi.web;
import io.moduleapi.dto.ExpertProfileRegisterRequest;
import io.moduleapi.service.ExpertProfileService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/experts")
@RequiredArgsConstructor
public class ExpertProfileController {

    private final ExpertProfileService expertProfileService;

    @PostMapping("/profile")
    public ResponseEntity<Long> registerProfile(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody ExpertProfileRegisterRequest request) {
        return ResponseEntity.ok(expertProfileService.registerProfile(userDetails.getUsername(), request));
    }
}

