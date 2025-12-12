package com.inapmalang.inapmalang_backend.mapper;

import com.inapmalang.inapmalang_backend.dto.PromosiRequestDTO;
import com.inapmalang.inapmalang_backend.dto.PromosiResponseDTO;
import com.inapmalang.inapmalang_backend.entity.Penginapan;
import com.inapmalang.inapmalang_backend.entity.Promosi;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Component
public class PromosiMapper {

    public Promosi toEntity(PromosiRequestDTO dto, Penginapan penginapan) {
        Promosi promosi = new Promosi();
        promosi.setPenginapan(penginapan);
        promosi.setPeriodePromosiMulai(dto.getPeriodePromosiMulai());
        promosi.setPeriodePromosiAkhir(dto.getPeriodePromosiAkhir());
        promosi.setLamaSewa(dto.getLamaSewa());

        promosi.setBesarPromo(BigDecimal.valueOf(dto.getBesarPromo().longValue()));

        return promosi;
    }

    public PromosiResponseDTO toResponseDTO(Promosi entity) {
        PromosiResponseDTO dto = new PromosiResponseDTO();
        dto.setId(entity.getId());
        dto.setPenginapanId(entity.getPenginapan().getId());
        dto.setPeriodePromosiMulai(entity.getPeriodePromosiMulai());
        dto.setPeriodePromosiAkhir(entity.getPeriodePromosiAkhir());
        dto.setLamaSewa(entity.getLamaSewa());

        BigDecimal besarPromo = entity.getBesarPromo() != null
                ? entity.getBesarPromo().setScale(2, RoundingMode.HALF_UP)
                : null;

        dto.setBesarPromo(besarPromo);

        return dto;
    }
}