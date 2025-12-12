package com.inapmalang.inapmalang_backend.controller;

import com.inapmalang.inapmalang_backend.dto.PromosiRequestDTO;
import com.inapmalang.inapmalang_backend.dto.PromosiResponseDTO;
import com.inapmalang.inapmalang_backend.service.PromosiService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/promosi")
@RequiredArgsConstructor
public class PromosiController {

    private final PromosiService promosiService;

    // Public: Semua bisa lihat promosi penginapan
    @GetMapping("/penginapan/{idPenginapan}")
    public ResponseEntity<List<PromosiResponseDTO>> getByPenginapanId(@PathVariable Long idPenginapan) {
        return ResponseEntity.ok(promosiService.getByPenginapanId(idPenginapan));
    }

    // Private: Hanya MERCHANT yang bisa menambahkan promosi
    @PostMapping
    @PreAuthorize("hasRole('MERCHANT')")
    public ResponseEntity<PromosiResponseDTO> create(@Valid @RequestBody PromosiRequestDTO dto) {
        return ResponseEntity.ok(promosiService.create(dto));
    }

    // Private: Hanya MERCHANT yang bisa menghapus promosi
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('MERCHANT')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        promosiService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
