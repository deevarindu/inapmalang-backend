package com.inapmalang.inapmalang_backend.service.impl;

import com.inapmalang.inapmalang_backend.dto.GambarPenginapanRequestDTO;
import com.inapmalang.inapmalang_backend.dto.GambarPenginapanResponseDTO;
import com.inapmalang.inapmalang_backend.entity.GambarPenginapan;
import com.inapmalang.inapmalang_backend.entity.Penginapan;
import com.inapmalang.inapmalang_backend.exception.ResourceNotFoundException;
import com.inapmalang.inapmalang_backend.mapper.GambarPenginapanMapper;
import com.inapmalang.inapmalang_backend.repository.GambarPenginapanRepository;
import com.inapmalang.inapmalang_backend.repository.PenginapanRepository;
import com.inapmalang.inapmalang_backend.service.GambarPenginapanService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class GambarPenginapanServiceImpl implements GambarPenginapanService {

    private final GambarPenginapanRepository gambarRepo;
    private final PenginapanRepository penginapanRepo;
    private final GambarPenginapanMapper mapper;

    public GambarPenginapanServiceImpl(GambarPenginapanRepository gambarRepo, PenginapanRepository penginapanRepo, GambarPenginapanMapper mapper) {
        this.gambarRepo = gambarRepo;
        this.penginapanRepo = penginapanRepo;
        this.mapper = mapper;
    }

    @Override
    public GambarPenginapanResponseDTO create(GambarPenginapanRequestDTO requestDTO) {
        Penginapan penginapan = penginapanRepo.findById(requestDTO.getIdPenginapan())
                .orElseThrow(() -> new ResourceNotFoundException("Penginapan tidak ditemukan"));

        GambarPenginapan gambar = mapper.toEntity(requestDTO);
        gambar.setPenginapan(penginapan);

        return mapper.toResponseDTO(gambarRepo.save(gambar));
    }

    @Override
    public GambarPenginapanResponseDTO getById(Long id) {
        GambarPenginapan gambar = gambarRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Gambar tidak ditemukan"));
        return mapper.toResponseDTO(gambar);
    }

    @Override
    public List<GambarPenginapanResponseDTO> getByPenginapanId(Long idPenginapan) {
        return gambarRepo.findByPenginapanId(idPenginapan).stream()
                .map(mapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public GambarPenginapanResponseDTO update(Long id, GambarPenginapanRequestDTO requestDTO) {
        GambarPenginapan gambar = gambarRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Gambar tidak ditemukan"));

        gambar.setUrlGambar(requestDTO.getUrlGambar());
        gambar.setDeskripsi(requestDTO.getDeskripsi());

        return mapper.toResponseDTO(gambarRepo.save(gambar));
    }

    @Override
    public void delete(Long id) {
        GambarPenginapan gambar = gambarRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Gambar tidak ditemukan"));
        gambarRepo.delete(gambar);
    }
}