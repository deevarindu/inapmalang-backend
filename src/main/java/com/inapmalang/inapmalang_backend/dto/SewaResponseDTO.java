package com.inapmalang.inapmalang_backend.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SewaResponseDTO {

    private Long id;
    private Long penginapanId;
    private Long customerId;
    private LocalDate tanggalMulai;
    private LocalDate tanggalSelesai;
    private String catatan;
    private String status;
}