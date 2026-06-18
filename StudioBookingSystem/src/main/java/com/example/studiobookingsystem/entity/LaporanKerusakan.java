package com.example.studiobookingsystem.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;

@Entity
@Table(name = "LaporanKerusakan")
@Data
public class LaporanKerusakan {
    @Id
    @Column(name = "laporanID", length = 50)
    private String laporanID;

    @ManyToOne
    @JoinColumn(name = "adminID", nullable = false)
    private Admin admin;

    @ManyToOne
    @JoinColumn(name = "alatID", nullable = false)
    private AlatMusik alatMusik;

    @ManyToOne
    @JoinColumn(name = "invoiceID")
    private Pembayaran pembayaran;

    @Column(name = "deskripsi", columnDefinition = "TEXT")
    private String deskripsi;

    @Column(name = "estimasiBiaya", precision = 15, scale = 2)
    private BigDecimal estimasiBiaya;
}