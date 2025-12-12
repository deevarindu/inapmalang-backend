package com.inapmalang.inapmalang_backend.service;

import com.inapmalang.inapmalang_backend.dto.GambarPenginapanRequestDTO;
import com.inapmalang.inapmalang_backend.dto.GambarPenginapanResponseDTO;

import java.util.List;

public interface GambarPenginapanService {
    GambarPenginapanResponseDTO create(GambarPenginapanRequestDTO requestDTO);
    GambarPenginapanResponseDTO getById(Long id);
    List<GambarPenginapanResponseDTO> getByPenginapanId(Long idPenginapan);
    GambarPenginapanResponseDTO update(Long id, GambarPenginapanRequestDTO requestDTO);
    void delete(Long id);
}