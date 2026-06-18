package com.example.studiobookingsystem.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;

@Entity
@Table(name = "Pembayaran")
@Data
public class Pembayaran {
    @Id
    @Column(name = "invoiceID", length = 50)
    private String invoiceID;

    @OneToOne
    @JoinColumn(name = "bookingID", unique = true, nullable = false)
    private Reservasi reservasi;

    @Column(name = "totalBayar", nullable = false, precision = 15, scale = 2)
    private BigDecimal totalBayar;

    @Column(name = "denda", precision = 15, scale = 2)
    private BigDecimal denda = BigDecimal.ZERO;

    @Column(name = "metodeBayar", length = 50)
    private String metodeBayar;
}