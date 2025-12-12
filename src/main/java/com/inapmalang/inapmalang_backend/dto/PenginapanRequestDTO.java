package com.inapmalang.inapmalang_backend.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Map;

@Data
public class PenginapanRequestDTO {

    private String namaPenginapan;
    private String jenisPenginapan;
    private String lokasiKota;
    private String alamatLengkap;
    private String deskripsi;
    private String linkMaps;
    private BigDecimal hargaPerMalam;

    private String fasilitasSummary;
}