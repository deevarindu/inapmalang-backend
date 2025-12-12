package com.inapmalang.inapmalang_backend.mapper;

import com.inapmalang.inapmalang_backend.dto.ReviewRequestDTO;
import com.inapmalang.inapmalang_backend.dto.ReviewResponseDTO;
import com.inapmalang.inapmalang_backend.entity.Penginapan;
import com.inapmalang.inapmalang_backend.entity.Review;
import org.springframework.stereotype.Component;

@Component
public class ReviewMapper {

    public Review toEntity(ReviewRequestDTO dto, Penginapan penginapan) {
        Review review = new Review();
        review.setPenginapan(penginapan);
        review.setRating(dto.getRating());
        review.setKomentar(dto.getKomentar());
        return review;
    }

    public ReviewResponseDTO toResponseDTO(Review entity) {
        ReviewResponseDTO dto = new ReviewResponseDTO();
        dto.setId(entity.getId());
        dto.setPenginapanId(entity.getPenginapan().getId());
        dto.setRating(entity.getRating());
        dto.setKomentar(entity.getKomentar());
        return dto;
    }
}