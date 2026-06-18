package com.example.studiobookingsystem.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@Entity
@Table(name = "Reservasi")
@Data
public class Reservasi {
    @Id
    @Column(name = "bookingID", length = 50)
    private String bookingID;

    @ManyToOne
    @JoinColumn(name = "pelangganID", nullable = false)
    private Pelanggan pelanggan;

    @ManyToOne
    @JoinColumn(name = "adminID", nullable = false)
    private Admin admin;

    @ManyToOne
    @JoinColumn(name = "studioID", nullable = false)
    private Studio studio;

    @Column(name = "waktuMulai", nullable = false)
    private LocalDateTime waktuMulai;

    @Column(name = "waktuSelesai", nullable = false)
    private LocalDateTime waktuSelesai;

    @Column(name = "statusBooking", length = 20)
    private String statusBooking;

    // --- TAMBAHAN UNTUK FASE 2: AKUMULASI BIAYA & PROFIT RIIL (ABC) ---

    @Column(name = "totalBebanOverhead", precision = 15, scale = 2)
    private BigDecimal totalBebanOverhead;

    @Column(name = "totalBebanDepresiasi", precision = 15, scale = 2)
    private BigDecimal totalBebanDepresiasi;

    @Column(name = "profitBersihRiil", precision = 15, scale = 2)
    private BigDecimal profitBersihRiil;

    /**
     * Menghitung durasi pemakaian studio dalam satuan jam.
     * Menggunakan ChronoUnit untuk akurasi durasi objek LocalDateTime.
     */
    @Transient
    public long getDurasiJam() {
        if (waktuMulai == null || waktuSelesai == null) {
            return 0;
        }
        // PERBAIKAN: Tambahkan tanda titik antara ChronoUnit dan HOURS
        long jam = ChronoUnit.HOURS.between(waktuMulai, waktuSelesai);

        // Proteksi jika user memesan kurang dari 1 jam tetap dihitung minimum 1 jam
        return (jam <= 0) ? 1 : jam;
    }
}