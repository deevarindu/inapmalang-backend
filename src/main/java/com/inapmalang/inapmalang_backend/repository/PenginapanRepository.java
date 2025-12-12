package com.inapmalang.inapmalang_backend.repository;

import com.inapmalang.inapmalang_backend.entity.Penginapan;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface PenginapanRepository extends JpaRepository<Penginapan, Long> {

    List<Penginapan> findAllByOrderByUpdatedAtDesc();

    List<Penginapan> findByJenisPenginapanIgnoreCase(String jenisPenginapan);

    List<Penginapan> findByHargaPerMalamBetween(BigDecimal min, BigDecimal max);

    Page<Penginapan> findAll(Pageable pageable);

    Page<Penginapan> findByNamaPenginapanContainingIgnoreCaseOrLokasiKotaContainingIgnoreCase(
            String namaPenginapan, String lokasiKota, Pageable pageable
    );
}