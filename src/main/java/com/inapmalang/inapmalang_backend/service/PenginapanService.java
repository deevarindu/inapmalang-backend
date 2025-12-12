package com.inapmalang.inapmalang_backend.service;

import com.inapmalang.inapmalang_backend.dto.PenginapanRequestDTO;
import com.inapmalang.inapmalang_backend.dto.PenginapanResponseDTO;
import org.springframework.data.domain.Page;

import java.util.List;

public interface PenginapanService {
    List<PenginapanResponseDTO> getAll();
    PenginapanResponseDTO getById(Long id);
    PenginapanResponseDTO create(PenginapanRequestDTO requestDTO);
    PenginapanResponseDTO update(Long id, PenginapanRequestDTO dto);
    void delete(Long id);
    List<PenginapanResponseDTO> getByLastUpdated();
    List<PenginapanResponseDTO> getByJenisPenginapan(String jenisPenginapan);
    List<PenginapanResponseDTO> getByHargaRange(Integer min, Integer max);

    Page<PenginapanResponseDTO> getPaginated(int page, int size);

    Page<PenginapanResponseDTO> searchByNamaOrLokasi(String keyword, int page, int size);
}
