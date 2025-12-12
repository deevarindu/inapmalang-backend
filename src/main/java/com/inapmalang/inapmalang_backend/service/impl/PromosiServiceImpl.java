package com.inapmalang.inapmalang_backend.service.impl;

import com.inapmalang.inapmalang_backend.dto.PromosiRequestDTO;
import com.inapmalang.inapmalang_backend.dto.PromosiResponseDTO;
import com.inapmalang.inapmalang_backend.entity.Penginapan;
import com.inapmalang.inapmalang_backend.entity.Promosi;
import com.inapmalang.inapmalang_backend.exception.ResourceNotFoundException;
import com.inapmalang.inapmalang_backend.mapper.PromosiMapper;
import com.inapmalang.inapmalang_backend.repository.PenginapanRepository;
import com.inapmalang.inapmalang_backend.repository.PromosiRepository;
import com.inapmalang.inapmalang_backend.service.PromosiService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // ← GANTI INI!

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class PromosiServiceImpl implements PromosiService {

    private final PromosiRepository promosiRepository;
    private final PenginapanRepository penginapanRepository;
    private final PromosiMapper mapper;

    public PromosiServiceImpl(PromosiRepository promosiRepository, PenginapanRepository penginapanRepository, PromosiMapper mapper) {
        this.promosiRepository = promosiRepository;
        this.penginapanRepository = penginapanRepository;
        this.mapper = mapper;
    }

    @Override
    public List<PromosiResponseDTO> getByPenginapanId(Long penginapanId) {
        return promosiRepository.findByPenginapanId(penginapanId)
                .stream()
                .map(mapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public PromosiResponseDTO create(PromosiRequestDTO dto) {
        Penginapan penginapan = penginapanRepository.findById(dto.getPenginapanId())
                .orElseThrow(() -> new ResourceNotFoundException("Penginapan tidak ditemukan"));

        Promosi promosi = mapper.toEntity(dto, penginapan);
        return mapper.toResponseDTO(promosiRepository.save(promosi));
    }

    @Override
    public void delete(Long id) {
        if (!promosiRepository.existsById(id)) {
            throw new ResourceNotFoundException("Promosi tidak ditemukan");
        }
        promosiRepository.deleteById(id);
    }
}