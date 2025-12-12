package com.inapmalang.inapmalang_backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GambarPenginapanRequestDTO {
    @NotNull
    private Long idPenginapan;

    @NotBlank
    private String urlGambar;

    private String deskripsi;
}
