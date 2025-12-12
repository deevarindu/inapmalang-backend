package com.inapmalang.inapmalang_backend.controller;

import com.inapmalang.inapmalang_backend.dto.ReviewRequestDTO;
import com.inapmalang.inapmalang_backend.dto.ReviewResponseDTO;
import com.inapmalang.inapmalang_backend.entity.Penginapan;
import com.inapmalang.inapmalang_backend.entity.Review;
import com.inapmalang.inapmalang_backend.exception.ResourceNotFoundException;
import com.inapmalang.inapmalang_backend.mapper.ReviewMapper;
import com.inapmalang.inapmalang_backend.repository.PenginapanRepository;
import com.inapmalang.inapmalang_backend.repository.ReviewRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/review")
public class ReviewController {

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private PenginapanRepository penginapanRepository;

    @Autowired
    private ReviewMapper mapper;

    @GetMapping("/penginapan/{penginapanId}")
    public ResponseEntity<List<ReviewResponseDTO>> getByPenginapanId(@PathVariable Long penginapanId) {
        List<Review> reviews = reviewRepository.findByPenginapanId(penginapanId);
        return ResponseEntity.ok(reviews.stream()
                .map(mapper::toResponseDTO)
                .toList());
    }

    @PostMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ReviewResponseDTO> create(@Valid @RequestBody ReviewRequestDTO dto) {
        Penginapan penginapan = penginapanRepository.findById(dto.getPenginapanId())
                .orElseThrow(() -> new ResourceNotFoundException("Penginapan tidak ditemukan"));

        Review review = mapper.toEntity(dto, penginapan);
        Review saved = reviewRepository.save(review);

        return ResponseEntity.ok(mapper.toResponseDTO(saved));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        if (!reviewRepository.existsById(id)) {
            throw new ResourceNotFoundException("Review tidak ditemukan");
        }
        reviewRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}