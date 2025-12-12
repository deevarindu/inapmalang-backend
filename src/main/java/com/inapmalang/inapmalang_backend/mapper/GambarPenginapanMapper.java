package com.inapmalang.inapmalang_backend.mapper;

import com.inapmalang.inapmalang_backend.dto.GambarPenginapanRequestDTO;
import com.inapmalang.inapmalang_backend.dto.GambarPenginapanResponseDTO;
import com.inapmalang.inapmalang_backend.entity.GambarPenginapan;
import org.springframework.stereotype.Component;

@Component
public class GambarPenginapanMapper {

    public GambarPenginapan toEntity(GambarPenginapanRequestDTO dto) {
        GambarPenginapan entity = new GambarPenginapan();
        entity.setUrlGambar(dto.getUrlGambar());
        entity.setDeskripsi(dto.getDeskripsi());
        return entity;
    }

    public GambarPenginapanResponseDTO toResponseDTO(GambarPenginapan entity) {
        return new GambarPenginapanResponseDTO(
                entity.getIdGambar(),
                entity.getUrlGambar(),
                entity.getDeskripsi()
        );
    }
}