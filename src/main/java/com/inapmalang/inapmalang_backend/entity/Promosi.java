package com.inapmalang.inapmalang_backend.entity;

import jakarta.persistence.*;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import lombok.*;
import org.hibernate.annotations.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "promosi",
        indexes = {
                @Index(name = "idx_promosi_penginapan", columnList = "id_penginapan")
        })
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@DynamicInsert
@DynamicUpdate
public class Promosi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_penginapan", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Penginapan penginapan;

    @Column(name = "periode_promosi_mulai", nullable = false)
    private LocalDate periodePromosiMulai;

    @Column(name = "periode_promosi_akhir", nullable = false)
    private LocalDate periodePromosiAkhir;

    @Column(name = "lama_sewa", nullable = false, length = 50)
    private String lamaSewa;

    @Column(name = "besar_promo", nullable = false, precision = 5, scale = 2)
    private BigDecimal besarPromo;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}