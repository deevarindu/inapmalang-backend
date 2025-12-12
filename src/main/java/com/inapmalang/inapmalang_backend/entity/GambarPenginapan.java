package com.inapmalang.inapmalang_backend.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDateTime;

@Entity
@Table(name = "gambar_penginapan")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GambarPenginapan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_gambar", updatable = false, insertable = false)
    private Long idGambar;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "id_penginapan",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_gambar_penginapan_penginapan")
    )
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Penginapan penginapan;

    @Column(name = "url_gambar", columnDefinition = "TEXT", nullable = false)
    private String urlGambar;

    @Column(name = "deskripsi")
    private String deskripsi;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}