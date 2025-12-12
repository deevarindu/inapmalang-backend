package com.inapmalang.inapmalang_backend.repository;

import com.inapmalang.inapmalang_backend.entity.Promosi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PromosiRepository extends JpaRepository<Promosi, Long> {
    List<Promosi> findByPenginapanId(Long penginapanId);
}