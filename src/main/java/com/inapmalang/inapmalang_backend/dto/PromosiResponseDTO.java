package com.inapmalang.inapmalang_backend.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PromosiResponseDTO {

    private Long id;
    private Long penginapanId;
    private LocalDate periodePromosiMulai;
    private LocalDate periodePromosiAkhir;
    private String lamaSewa;

    private BigDecimal besarPromo;
}