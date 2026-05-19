package io.moduleapi.web;
import io.moduleapi.dto.SettlementResponse;
import io.moduleapi.service.SettlementService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/settlements")
@RequiredArgsConstructor
public class SettlementController {

    private final SettlementService settlementService;

    @GetMapping("/my")
    public ResponseEntity<List<SettlementResponse>> getMySettlements(@AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(settlementService.getMySettlements(userDetails.getUsername()));
    }
}

