package com.inapmalang.inapmalang_backend.repository;

import com.inapmalang.inapmalang_backend.entity.GambarPenginapan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GambarPenginapanRepository extends JpaRepository<GambarPenginapan, Long> {
    List<GambarPenginapan> findByPenginapanId(Long penginapanId);
}