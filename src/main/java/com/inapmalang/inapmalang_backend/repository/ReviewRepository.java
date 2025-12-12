package com.inapmalang.inapmalang_backend.repository;

import com.inapmalang.inapmalang_backend.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {

    List<Review> findByPenginapanId(Long penginapanId);

    @Query("SELECT AVG(r.rating) FROM Review r WHERE r.penginapan.id = :penginapanId")
    Double findAverageRatingByPenginapanId(Long penginapanId);

    @Query("SELECT COUNT(r) FROM Review r WHERE r.penginapan.id = :penginapanId")
    Long countByPenginapanId(Long penginapanId);
}