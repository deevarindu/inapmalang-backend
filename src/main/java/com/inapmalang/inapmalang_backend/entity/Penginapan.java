package com.inapmalang.inapmalang_backend.entity;

import jakarta.persistence.*;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import lombok.*;
import org.hibernate.annotations.*;
import org.hibernate.type.SqlTypes;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(
        name = "penginapan",
        indexes = {
                @Index(name = "idx_penginapan_created_by", columnList = "created_by")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@DynamicInsert
@DynamicUpdate
public class Penginapan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nama_penginapan", nullable = false)
    private String namaPenginapan;

    @Column(name = "jenis_penginapan", nullable = false)
    private String jenisPenginapan;

    @Column(name = "lokasi_kota", nullable = false)
    private String lokasiKota;

    @Column(name = "alamat_lengkap", nullable = false)
    private String alamatLengkap;

    @Column(name = "deskripsi", columnDefinition = "TEXT")
    private String deskripsi;

    @Column(name = "link_maps", columnDefinition = "TEXT")
    private String linkMaps;

    @Column(name = "harga_per_malam", precision = 12, scale = 2, nullable = false)
    private BigDecimal hargaPerMalam;

    @Column(name = "fasilitas_summary", columnDefinition = "json")
    @JdbcTypeCode(SqlTypes.JSON)
    private String fasilitasSummary;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "created_by",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_penginapan_created_by")
    )
    @OnDelete(action = OnDeleteAction.CASCADE)
    private User createdBy;
}