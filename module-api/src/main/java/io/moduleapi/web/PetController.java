package io.moduleapi.web;
import io.moduleapi.dto.PetRegisterRequest;
import io.moduleapi.dto.PetResponse;
import io.moduleapi.service.PetService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/pets")
@RequiredArgsConstructor
public class PetController {

    private final PetService petService;

    @PostMapping
    public ResponseEntity<Long> registerPet(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody PetRegisterRequest request) {
        return ResponseEntity.ok(petService.registerPet(userDetails.getUsername(), request));
    }

    @GetMapping("/my")
    public ResponseEntity<List<PetResponse>> getMyPets(@AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(petService.getMyPets(userDetails.getUsername()));
    }
}

