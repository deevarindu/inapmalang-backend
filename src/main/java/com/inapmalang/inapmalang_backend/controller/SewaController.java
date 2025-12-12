package com.inapmalang.inapmalang_backend.controller;

import com.inapmalang.inapmalang_backend.dto.SewaRequestDTO;
import com.inapmalang.inapmalang_backend.dto.SewaResponseDTO;
import com.inapmalang.inapmalang_backend.service.SewaService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sewa")
public class SewaController {

    private final SewaService sewaService;

    @Autowired
    public SewaController(SewaService sewaService) {
        this.sewaService = sewaService;
    }

    @PostMapping
    public ResponseEntity<SewaResponseDTO> ajukanSewa(@RequestBody @Valid SewaRequestDTO requestDTO, HttpServletRequest request) {
        Long customerId = getCurrentUserId(request); // Dapatkan dari JWT
        SewaResponseDTO response = sewaService.ajukanSewa(requestDTO, customerId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/riwayat")
    public ResponseEntity<List<SewaResponseDTO>> getRiwayatSewa(HttpServletRequest request) {
        Long customerId = getCurrentUserId(request);
        List<SewaResponseDTO> riwayat = sewaService.getRiwayatSewa(customerId);
        return ResponseEntity.ok(riwayat);
    }

    private Long getCurrentUserId(HttpServletRequest request) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new RuntimeException("Anda belum login");
        }

        String username = authentication.getName(); // Nama user dari JWT
        
        throw new RuntimeException("Implementasi getCustomerIdFromToken belum lengkap. Lihat catatan di bawah.");
    }
}