//package com.inapmalang.inapmalang_backend.service.impl;
//
//import com.inapmalang.inapmalang_backend.dto.ReviewRequestDTO;
//import com.inapmalang.inapmalang_backend.dto.ReviewResponseDTO;
//import com.inapmalang.inapmalang_backend.entity.Penginapan;
//import com.inapmalang.inapmalang_backend.entity.Review;
//import com.inapmalang.inapmalang_backend.exception.ResourceNotFoundException;
//import com.inapmalang.inapmalang_backend.mapper.ReviewMapper;
//import com.inapmalang.inapmalang_backend.repository.PenginapanRepository;
//import com.inapmalang.inapmalang_backend.repository.ReviewRepository;
//import com.inapmalang.inapmalang_backend.service.ReviewService;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional; // ← GANTI INI!
//
//import java.util.List;
//import java.util.stream.Collectors;
//
//@Service
//@Transactional // ← Pakai spring, bukan jakarta
//public class ReviewServiceImpl implements ReviewService {
//
//    private final ReviewRepository reviewRepository;
//    private final PenginapanRepository penginapanRepository;
//    private final ReviewMapper mapper;
//
//    public ReviewServiceImpl(ReviewRepository reviewRepository,
//                             PenginapanRepository penginapanRepository,
//                             ReviewMapper mapper) {
//        this.reviewRepository = reviewRepository;
//        this.penginapanRepository = penginapanRepository;
//        this.mapper = mapper;
//    }
//
//    @Override
//    public List<ReviewResponseDTO> getByPenginapanId(Long penginapanId) {
//        return reviewRepository.findByPenginapanId(penginapanId)
//                .stream()
//                .map(mapper::toResponseDTO)
//                .collect(Collectors.toList());
//    }
//
//    @Override
//    public ReviewResponseDTO create(ReviewRequestDTO dto) {
//        Penginapan penginapan = penginapanRepository.findById(dto.getPenginapanId())
//                .orElseThrow(() -> new ResourceNotFoundException("Penginapan tidak ditemukan"));
//
//        Review review = mapper.toEntity(dto, penginapan);
//        return mapper.toResponseDTO(reviewRepository.save(review));
//    }
//
//    @Override
//    public void delete(Long id) {
//        if (!reviewRepository.existsById(id)) {
//            throw new ResourceNotFoundException("Review tidak ditemukan");
//        }
//        reviewRepository.deleteById(id);
//    }
//
//    @Override
//    public Double findAverageRatingByPenginapanId(Long penginapanId) {
//        return reviewRepository.findAverageRatingByPenginapanId(penginapanId);
//    }
//
//    @Override
//    public Long countByPenginapanId(Long penginapanId) {
//        return reviewRepository.countByPenginapanId(penginapanId);
//    }
//}