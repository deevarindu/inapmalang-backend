package com.inapmalang.inapmalang_backend.service;

import com.inapmalang.inapmalang_backend.dto.PromosiRequestDTO;
import com.inapmalang.inapmalang_backend.dto.PromosiResponseDTO;

import java.util.List;

public interface PromosiService {
    List<PromosiResponseDTO> getByPenginapanId(Long penginapanId);
    PromosiResponseDTO create(PromosiRequestDTO dto);
    void delete(Long id);
}
