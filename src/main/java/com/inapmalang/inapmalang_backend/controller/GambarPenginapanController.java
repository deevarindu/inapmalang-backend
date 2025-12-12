package com.inapmalang.inapmalang_backend.controller;

import com.inapmalang.inapmalang_backend.dto.GambarPenginapanRequestDTO;
import com.inapmalang.inapmalang_backend.dto.GambarPenginapanResponseDTO;
import com.inapmalang.inapmalang_backend.service.GambarPenginapanService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/gambar-penginapan")
@RequiredArgsConstructor
public class GambarPenginapanController {

    private final GambarPenginapanService gambarPenginapanService;

    @PostMapping
    public ResponseEntity<GambarPenginapanResponseDTO> create(@RequestBody @Valid GambarPenginapanRequestDTO dto) {
        return ResponseEntity.ok(gambarPenginapanService.create(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<GambarPenginapanResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(gambarPenginapanService.getById(id));
    }

    @GetMapping("/penginapan/{idPenginapan}")
    public ResponseEntity<List<GambarPenginapanResponseDTO>> getByPenginapanId(@PathVariable Long idPenginapan) {
        return ResponseEntity.ok(gambarPenginapanService.getByPenginapanId(idPenginapan));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GambarPenginapanResponseDTO> update(@PathVariable Long id, @RequestBody @Valid GambarPenginapanRequestDTO dto) {
        return ResponseEntity.ok(gambarPenginapanService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        gambarPenginapanService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
