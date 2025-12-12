package com.inapmalang.inapmalang_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PenginapanResponseDTO {
    private Long id;
    private String namaPenginapan;
    private String jenisPenginapan;
    private String lokasiKota;
    private String alamatLengkap;
    private String deskripsi;
    private String linkMaps;
    private BigDecimal hargaPerMalam;
    private String fasilitasSummary;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private Double averageRating;
    private Long totalReviews;
}