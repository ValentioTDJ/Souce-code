package com.example.studiobookingsystem.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.math.BigDecimal;

@Entity
@Table(name = "Pelanggan")
@PrimaryKeyJoinColumn(name = "userID")
@Data
@EqualsAndHashCode(callSuper = true)
public class Pelanggan extends User {

    @Column(name = "nik", unique = true, nullable = false, length = 16)
    private String nik;

    @Column(name = "deposit", precision = 15, scale = 2)
    private BigDecimal deposit = BigDecimal.ZERO;

    @Column(name = "isBlacklisted")
    private Boolean isBlacklisted = false;
}