package com.inapmalang.inapmalang_backend.service;

import com.inapmalang.inapmalang_backend.dto.SewaRequestDTO;
import com.inapmalang.inapmalang_backend.dto.SewaResponseDTO;

import java.util.List;

public interface SewaService {
    SewaResponseDTO ajukanSewa(SewaRequestDTO requestDTO, Long customerId);
    List<SewaResponseDTO> getRiwayatSewa(Long customerId);
}