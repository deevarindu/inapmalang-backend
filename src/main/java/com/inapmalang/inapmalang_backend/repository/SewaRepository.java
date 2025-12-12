package com.inapmalang.inapmalang_backend.repository;

import com.inapmalang.inapmalang_backend.entity.Sewa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SewaRepository extends JpaRepository<Sewa, Long> {
    List<Sewa> findByCustomerId(Long customerId);
}