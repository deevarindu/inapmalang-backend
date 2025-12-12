package com.inapmalang.inapmalang_backend.dto;

import jakarta.validation.constraints.*;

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
public class PromosiRequestDTO {

    @NotNull(message = "ID penginapan wajib diisi")
    private Long penginapanId;

    @NotNull(message = "Periode mulai wajib diisi")
    private LocalDate periodePromosiMulai;

    @NotNull(message = "Periode akhir wajib diisi")
    private LocalDate periodePromosiAkhir;

    @NotBlank(message = "Lama sewa wajib diisi")
    private String lamaSewa;

    @NotNull(message = "Besar promo wajib diisi")
    @Min(value = 1, message = "Promo minimal 1%")
    @Max(value = 100, message = "Promo maksimal 100%")
    private BigDecimal besarPromo;
}