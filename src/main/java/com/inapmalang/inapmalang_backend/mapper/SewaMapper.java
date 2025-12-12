package com.inapmalang.inapmalang_backend.mapper;

import com.inapmalang.inapmalang_backend.dto.SewaRequestDTO;
import com.inapmalang.inapmalang_backend.dto.SewaResponseDTO;
import com.inapmalang.inapmalang_backend.entity.Penginapan;
import com.inapmalang.inapmalang_backend.entity.Sewa;
import com.inapmalang.inapmalang_backend.entity.User;
import org.springframework.stereotype.Component;

@Component
public class SewaMapper {

    public Sewa toEntity(SewaRequestDTO dto, Penginapan penginapan, User customer) {
        Sewa sewa = new Sewa();
        sewa.setPenginapan(penginapan);
        sewa.setCustomer(customer);
        sewa.setTanggalMulai(dto.getTanggalMulai());
        sewa.setTanggalSelesai(dto.getTanggalSelesai());
        sewa.setCatatan(dto.getCatatan());

        return sewa;
    }

    public SewaResponseDTO toResponseDTO(Sewa sewa) {
        SewaResponseDTO dto = new SewaResponseDTO();
        dto.setId(sewa.getId());
        dto.setPenginapanId(sewa.getPenginapan().getId());
        dto.setCustomerId(sewa.getCustomer().getId());
        dto.setTanggalMulai(sewa.getTanggalMulai());
        dto.setTanggalSelesai(sewa.getTanggalSelesai());
        dto.setCatatan(sewa.getCatatan());
        dto.setStatus(sewa.getStatus().name()); // Convert enum ke string untuk response
        return dto;
    }
}