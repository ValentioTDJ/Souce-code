package com.example.studiobookingsystem.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "AlatMusik")
@Data
public class AlatMusik {
    @Id
    @Column(name = "alatID", length = 50)
    private String alatID;

    @ManyToOne
    @JoinColumn(name = "studioID", nullable = false)
    private Studio studio;

    @Column(name = "namaAlat", nullable = false, length = 100)
    private String namaAlat;

    @Column(name = "kondisi", length = 50)
    private String kondisi;

    @Column(name = "jadwalServis")
    private LocalDate jadwalServis;

    // --- TAMBAHAN UNTUK FASE 1: ARSITEKTUR DATA ABC ---

    @Column(name = "hargaPerolehan")
    private double hargaPerolehan;

    @Column(name = "nilaiResidu")
    private double nilaiResidu;

    @Column(name = "lifespanJam")
    private int lifespanJam;

    @Column(name = "akumulasiJamPakai")
    private Integer akumulasiJamPakai;

    /**
     * Metode untuk menghitung biaya depresiasi alat per jam secara otomatis.
     * Menggunakan konsep dasar metode unit produksi/aktivitas.
     */
    @Transient // Tidak akan masuk database, pure untuk kalkulasi di memori
    public double getTarifDepresiasiPerJam() {
        if (lifespanJam <= 0) {
            return 0.0;
        }
        return (hargaPerolehan - nilaiResidu) / lifespanJam;
    }
}