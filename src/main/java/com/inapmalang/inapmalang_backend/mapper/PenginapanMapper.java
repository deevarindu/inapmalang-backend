package com.inapmalang.inapmalang_backend.mapper;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.inapmalang.inapmalang_backend.dto.PenginapanRequestDTO;
import com.inapmalang.inapmalang_backend.dto.PenginapanResponseDTO;
import com.inapmalang.inapmalang_backend.entity.Penginapan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class PenginapanMapper {

    @Autowired
    private ObjectMapper objectMapper;

    public Penginapan toEntity(PenginapanRequestDTO dto) {
        Penginapan entity = new Penginapan();
        entity.setNamaPenginapan(dto.getNamaPenginapan());
        entity.setJenisPenginapan(dto.getJenisPenginapan());
        entity.setLokasiKota(dto.getLokasiKota());
        entity.setAlamatLengkap(dto.getAlamatLengkap());
        entity.setDeskripsi(dto.getDeskripsi());
        entity.setLinkMaps(dto.getLinkMaps());
        entity.setHargaPerMalam(dto.getHargaPerMalam());

        try {
            String fasilitasJson = objectMapper.writeValueAsString(dto.getFasilitasSummary());
            entity.setFasilitasSummary(fasilitasJson);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Gagal mengubah Map menjadi JSON", e);
        }

        return entity;
    }

    public PenginapanResponseDTO toResponseDTO(Penginapan entity) {
        PenginapanResponseDTO dto = new PenginapanResponseDTO();
        dto.setId(entity.getId());
        dto.setNamaPenginapan(entity.getNamaPenginapan());
        dto.setJenisPenginapan(entity.getJenisPenginapan());
        dto.setLokasiKota(entity.getLokasiKota());
        dto.setAlamatLengkap(entity.getAlamatLengkap());
        dto.setDeskripsi(entity.getDeskripsi());
        dto.setLinkMaps(entity.getLinkMaps());
        dto.setHargaPerMalam(entity.getHargaPerMalam());
        dto.setFasilitasSummary(entity.getFasilitasSummary());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());

        return dto;
    }
}