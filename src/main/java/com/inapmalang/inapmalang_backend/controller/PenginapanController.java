package com.inapmalang.inapmalang_backend.controller;

import com.inapmalang.inapmalang_backend.dto.PenginapanRequestDTO;
import com.inapmalang.inapmalang_backend.dto.PenginapanResponseDTO;
import com.inapmalang.inapmalang_backend.service.PenginapanService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/penginapan")
@RequiredArgsConstructor
public class PenginapanController {

    private final PenginapanService service;

    // Public - semua orang bisa akses
    @GetMapping
    public List<PenginapanResponseDTO> getAllPenginapan() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PenginapanResponseDTO> getById(@PathVariable Long id) {
        try {
            PenginapanResponseDTO dto = service.getById(id);
            return ResponseEntity.ok(dto);
        } catch (NoSuchElementException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/latest")
    public List<PenginapanResponseDTO> getLatestPenginapan() {
        return service.getByLastUpdated();
    }

    @GetMapping("/jenis")
    public List<PenginapanResponseDTO> getByJenis(@RequestParam String jenis) {
        return service.getByJenisPenginapan(jenis);
    }

    @GetMapping("/harga")
    public List<PenginapanResponseDTO> getByHargaRange(
            @RequestParam Integer min,
            @RequestParam Integer max) {
        return service.getByHargaRange(min, max);
    }

    @GetMapping("/search")
    public Page<PenginapanResponseDTO> searchPenginapan(
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return service.searchByNamaOrLokasi(keyword, page, size);
    }

    @GetMapping("/page")
    public Page<PenginapanResponseDTO> getPaginatedPenginapan(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return service.getPaginated(page, size);
    }

    // Private - hanya MERCHANT
    @PostMapping
    @PreAuthorize("hasRole('MERCHANT')")
    @ResponseStatus(HttpStatus.CREATED)
    public PenginapanResponseDTO createPenginapan(@RequestBody @Valid PenginapanRequestDTO requestDTO) {
        return service.create(requestDTO);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('MERCHANT')")
    public ResponseEntity<PenginapanResponseDTO> updatePenginapan(
            @PathVariable Long id,
            @RequestBody @Valid PenginapanRequestDTO dto) {
        try {
            PenginapanResponseDTO updated = service.update(id, dto);
            return ResponseEntity.ok(updated);
        } catch (NoSuchElementException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('MERCHANT')")
    public ResponseEntity<Void> deletePenginapan(@PathVariable Long id) {
        try {
            service.delete(id);
            return ResponseEntity.noContent().build();
        } catch (NoSuchElementException ex) {
            return ResponseEntity.notFound().build();
        }
    }
}
