package com.example.studiobookingsystem.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "Studio")
@Data
public class Studio {
    @Id
    @Column(name = "studioID", length = 50)
    private String studioID;

    @Column(name = "namaStudio", nullable = false, length = 100)
    private String namaStudio;

    @Column(name = "hargaPerJam", nullable = false, precision = 15, scale = 2)
    private BigDecimal hargaPerJam;

    @Column(name = "statusRuangan", length = 20)
    private String statusRuangan;

    // Relasi Composition: Jika Studio dihapus, AlatMusik ikut terhapus
    @OneToMany(mappedBy = "studio", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<AlatMusik> daftarAlat;

    // --- TAMBAHAN UNTUK FASE 1: ARSITEKTUR DATA ABC (OVERHEAD) ---

    @Column(name = "tarifListrikPerJam", precision = 15, scale = 2)
    private BigDecimal tarifListrikPerJam;

    @Column(name = "biayaTetapPerJam", precision = 15, scale = 2) // Gaji proporsional/sewa/pemeliharaan ac
    private BigDecimal biayaTetapPerJam;

    /**
     * Mengembalikan total overhead ruangan (Listrik + Biaya Tetap) per jam.
     * Menggunakan BigDecimal untuk akurasi perhitungan akuntansi.
     */
    @Transient // Digunakan hanya di memori runtime saat kalkulasi ABC berlangsung
    public BigDecimal getTotalOverheadPerJam() {
        BigDecimal listrik = (tarifListrikPerJam != null) ? tarifListrikPerJam : BigDecimal.ZERO;
        BigDecimal tetap = (biayaTetapPerJam != null) ? biayaTetapPerJam : BigDecimal.ZERO;
        return listrik.add(tetap);
    }
}