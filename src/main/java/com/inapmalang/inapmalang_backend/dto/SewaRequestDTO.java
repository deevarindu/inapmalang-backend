package com.inapmalang.inapmalang_backend.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SewaRequestDTO {

    @NotNull(message = "ID penginapan wajib diisi")
    private Long penginapanId;

    @NotNull(message = "Tanggal mulai wajib diisi")
    private LocalDate tanggalMulai;

    @NotNull(message = "Tanggal selesai wajib diisi")
    private LocalDate tanggalSelesai;

    private String catatan;

    @NotNull(message = "Status sewa wajib diisi")
    private String status;
}