package com.inapmalang.inapmalang_backend.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GambarPenginapanResponseDTO {
    private Long idGambar;
    private String urlGambar;
    private String deskripsi;
}
