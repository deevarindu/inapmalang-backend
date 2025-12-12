package com.inapmalang.inapmalang_backend.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.inapmalang.inapmalang_backend.dto.PenginapanRequestDTO;
import com.inapmalang.inapmalang_backend.dto.PenginapanResponseDTO;
import com.inapmalang.inapmalang_backend.entity.Penginapan;
import com.inapmalang.inapmalang_backend.mapper.PenginapanMapper;
import com.inapmalang.inapmalang_backend.repository.PenginapanRepository;
import com.inapmalang.inapmalang_backend.repository.ReviewRepository;
import com.inapmalang.inapmalang_backend.service.PenginapanService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@Transactional
public class PenginapanServiceImpl implements PenginapanService {

    private final PenginapanRepository repository;
    private final PenginapanMapper mapper;
    private final ObjectMapper objectMapper;
    private final ReviewRepository reviewRepository;

    public PenginapanServiceImpl(
            PenginapanRepository repository,
            PenginapanMapper mapper,
            ObjectMapper objectMapper,
            ReviewRepository reviewRepository) {

        this.repository = repository;
        this.mapper = mapper;
        this.objectMapper = objectMapper;
        this.reviewRepository = reviewRepository;
    }

    @Override
    public List<PenginapanResponseDTO> getAll() {
        return repository.findAll()
                .stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    @Override
    public PenginapanResponseDTO getById(Long id) {
        Penginapan entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Penginapan tidak ditemukan"));
        return convertToResponseDTO(entity);
    }

    private PenginapanResponseDTO convertToResponseDTO(Penginapan penginapan) {
        PenginapanResponseDTO dto = mapper.toResponseDTO(penginapan);

        // 👇 GANTI DARI reviewService → MENJADI reviewRepository
        dto.setAverageRating(reviewRepository.findAverageRatingByPenginapanId(penginapan.getId()));
        dto.setTotalReviews(reviewRepository.countByPenginapanId(penginapan.getId()));

        return dto;
    }

    @Override
    public PenginapanResponseDTO create(PenginapanRequestDTO requestDTO) {
        Penginapan entity = mapper.toEntity(requestDTO);
        return mapper.toResponseDTO(repository.save(entity));
    }

    @Override
    public PenginapanResponseDTO update(Long id, PenginapanRequestDTO dto) {
        Penginapan entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Penginapan tidak ditemukan"));

        entity.setNamaPenginapan(dto.getNamaPenginapan());
        entity.setJenisPenginapan(dto.getJenisPenginapan());
        entity.setLokasiKota(dto.getLokasiKota());
        entity.setAlamatLengkap(dto.getAlamatLengkap());
        entity.setDeskripsi(dto.getDeskripsi());
        entity.setLinkMaps(dto.getLinkMaps());
        entity.setHargaPerMalam(dto.getHargaPerMalam());

        try {
            entity.setFasilitasSummary(objectMapper.writeValueAsString(dto.getFasilitasSummary()));
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Gagal memproses JSON", e);
        }

        return mapper.toResponseDTO(repository.save(entity));
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("Penginapan tidak ditemukan");
        }
        repository.deleteById(id);
    }

    @Override
    public List<PenginapanResponseDTO> getByLastUpdated() {
        return repository.findAllByOrderByUpdatedAtDesc()
                .stream()
                .map(mapper::toResponseDTO)
                .toList();
    }

    @Override
    public List<PenginapanResponseDTO> getByJenisPenginapan(String jenisPenginapan) {
        return repository.findByJenisPenginapanIgnoreCase(jenisPenginapan)
                .stream()
                .map(mapper::toResponseDTO)
                .toList();
    }

    @Override
    public List<PenginapanResponseDTO> getByHargaRange(Integer min, Integer max) {
        return repository.findByHargaPerMalamBetween(
                        new BigDecimal(min),
                        new BigDecimal(max))
                .stream()
                .map(mapper::toResponseDTO)
                .toList();
    }

    @Override
    public Page<PenginapanResponseDTO> getPaginated(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Penginapan> entityPage = repository.findAll(pageable);
        return entityPage.map(mapper::toResponseDTO);
    }

    @Override
    public Page<PenginapanResponseDTO> searchByNamaOrLokasi(String keyword, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Penginapan> entityPage = repository
                .findByNamaPenginapanContainingIgnoreCaseOrLokasiKotaContainingIgnoreCase(keyword, keyword, pageable);
        return entityPage.map(mapper::toResponseDTO);
    }
}